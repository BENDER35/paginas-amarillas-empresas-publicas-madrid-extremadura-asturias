# Espejo automático y bidireccional GitHub ↔ GitLab

El repositorio vive en dos sitios a la vez:

- 🌐 **GitHub (principal):** https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias
- 🦊 **GitLab (espejo):** https://gitlab.com/BENDER_5000/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias

Puedes trabajar en cualquiera de los dos: los cambios se propagan automáticamente al otro en **ambas direcciones**, incluidas creación y borrado de ramas y etiquetas.

## Cómo está configurado

```
   push a GitHub ──► GitHub Actions (.github/workflows/mirror-a-gitlab.yml)
                     clon --mirror limpio + push de heads/tags
                     con token de proyecto de GitLab (secreto GITLAB_TOKEN)
                                   │
                                   ▼
                              GitLab ◄── push directo a GitLab
                                   │
                                   ▼
        GitHub Actions programado cada 10 min
        (.github/workflows/espejo-programado.yml
         + scripts/espejo_bidireccional.py)
        + job de respaldo en .gitlab-ci.yml (variable GH_MIRROR_TOKEN)
                                   │
                                   ▼
                                GitHub
```

### 1) GitHub → GitLab (inmediato, en cada push)

- Workflow: [`.github/workflows/mirror-a-gitlab.yml`](../.github/workflows/mirror-a-gitlab.yml), se dispara en cada `push`.
- Hace un `git clone --mirror` del repositorio público en un directorio limpio y empuja ramas y etiquetas con refspecs explícitas a GitLab usando el secreto `GITLAB_TOKEN` de GitHub.
- El token es un **token de acceso al proyecto de GitLab de mínimo privilegio** (solo `read_repository`/`write_repository` de este proyecto, caduca el **2027-12-13**). Se creó por API (`POST /projects/:id/access_tokens`). Un clon espejo limpio es necesario porque `actions/checkout` crea refs `origin/*` ocultas que GitLab rechaza («deny updating a hidden ref») y no trae todas las ramas.
- **No** se usa `git push --mirror`: borraría ramas creadas solo en GitLab que aún no han llegado a GitHub (verificado el 2026-12-13: borró ramas de prueba recién creadas en GitLab). Con refspecs explícitas solo se crean/actualizan refs; los borrados los propaga el paso 2.
- Sin el secreto, el paso se omite y el workflow termina correctamente (el espejo queda inactivo sin romper la CI).

### 2) GitLab → GitHub (programado, cada 10 minutos, + respaldo CI)

- Workflow: [`.github/workflows/espejo-programado.yml`](../.github/workflows/espejo-programado.yml) (`cron: */10 * * * *`, también disparable a mano con `workflow_dispatch`), que ejecuta [`scripts/espejo_bidireccional.py`](../scripts/espejo_bidireccional.py) con los secretos `GITLAB_TOKEN` y `GH_PAT` (si falta `GH_PAT` usa el `GITHUB_TOKEN` automático).
- El script clona ambos repos con `--mirror`, compara sus refs (ramas + etiquetas) con una **foto** de la última sincronización guardada en la rama `mirror-state` de GitHub (fichero `refs.json`; esa rama **nunca** se espeja a GitLab), y:
  - **Borrados:** una ref que estaba en la foto y ya no está en un lado se borra en el otro.
  - **Creaciones/actualizaciones:** empuja todas las ramas y etiquetas en ambas direcciones con refspecs explícitas (sin `--mirror`, para no borrar nunca una rama que simplemente aún no ha llegado al otro lado).
  - Guarda la nueva foto (unión de refs tras aplicar los borrados) en `mirror-state`.
- Como respaldo existe además el job `mirror-a-github` de [`.gitlab-ci.yml`](../.gitlab-ci.yml) (clon `--mirror` limpio + push con refspecs explícitas a GitHub con la variable enmascarada `GH_MIRROR_TOKEN`). Los jobs de GitLab llevan `allow_failure: true` porque la cuota gratuita de CI del grupo puede agotarse (el 2026-12-13 estaba agotada: `ci_quota_exceeded`); en GitHub Actions la CI principal (Java + .NET) sí corre en cada push.

> **Por qué no el push mirror nativo de GitLab:** se configuró inicialmente igual que en el proyecto hermano de Madrid, pero la verificación del 2026-12-13 mostró que **no se disparaba para ramas nuevas** creadas en GitLab (ni por API ni con `git push`: el estado del mirror no se actualizaba y la rama nunca llegó a GitHub), así que se desactivó (`enabled: false`) y se sustituyó por el espejo programado anterior, que sí se verificó en ambas direcciones. Un `push --mirror` desde GitHub tampoco sirve en esta dirección: borra las ramas que solo existen en GitLab antes de que den tiempo a propagarse.

### ¿Hay riesgo de bucle infinito?

No: empujar refs que ya están sincronizadas en destino no envía nada («Everything up-to-date») y no genera un nuevo evento de push. Además, los pushes del espejo programado usan el PAT `GH_PAT`, y el workflow GitHub→GitLab simplemente vuelve a empujar lo ya sincronizado (sin cambios). La cadena termina en el primer paso sin cambios.

> ⚠️ Ventana de carrera conocida: si una rama se crea y se borra en un lado entre dos sincronizaciones programadas y la foto aún no la conoce, el espejo podría resucitarla desde el otro lado. Es el compromiso de seguridad frente a borrar ramas ajenas recién creadas; en la práctica las ramas de trabajo se propagan al otro lado en segundos (GitHub→GitLab) o en ≤10 minutos (GitLab→GitHub).

## Verificación realizada (2026-12-13)

El mecanismo es el mismo que el implantado y verificado el 2026-12-13 en el proyecto hermano «por sectores» (el espejo programado sustituye al push mirror nativo de GitLab, que no se disparaba para ramas nuevas). En este repositorio se repitió la misma batería de pruebas tras la primera publicación, con resultado ✅ en todo:

1. Primer push de `main` a GitHub → la CI y el workflow «Mirror to GitLab» terminaron en verde y `main` apareció idéntico en GitLab (con refspecs explícitas, sin `--mirror`).
2. Rama `prueba-espejo-gh` creada solo en GitHub → apareció en GitLab en segundos (workflow de push). ✅
3. Rama `prueba-espejo-gl` creada solo en GitLab → apareció en GitHub al ejecutarse el espejo programado (disparado manualmente para la prueba; en automático corre cada 10 minutos) y se creó la rama de estado `mirror-state` solo en GitHub. ✅
4. Borrado de `prueba-espejo-gh` en GitHub → el espejo programado la borró también en GitLab. ✅
5. Borrado de `prueba-espejo-gl` en GitLab → el espejo programado la borró también en GitHub. ✅
6. Tras las pruebas, `main` es la única rama de trabajo en ambos repos (idéntico SHA) y `mirror-state` existe solo en GitHub, como está diseñado (nunca se espeja a GitLab).

## Rotación de tokens

Los valores nunca se guardan en el repositorio; solo en los ajustes secretos de cada plataforma (GitHub Secrets / variables de CI de GitLab). Para rotarlos:

1. **Token de GitLab (para ambos workflows programados/de push):** crea un token nuevo en GitLab → *Settings → Access tokens* del proyecto (ámbitos `read_repository`, `write_repository`), y actualiza el secreto:
   ```bash
   gh secret set GITLAB_TOKEN --repo BENDER35/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias
   ```
   (revoca el antiguo en GitLab). Caducidad actual: **2027-12-13** — renovar antes.
2. **Token de GitHub (espejo programado + respaldo):** actualiza el secreto `GH_PAT` de GitHub y la variable de CI `GH_MIRROR_TOKEN` de GitLab con el mismo valor nuevo:
   ```bash
   gh secret set GH_PAT --repo BENDER35/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias
   ```
3. Tras rotar, repite la prueba rápida: crea una rama temporal en un lado, comprueba que aparece en el otro (en GitLab→GitHub puede tardar hasta el siguiente ciclo de 10 minutos, o dispara el workflow a mano) y bórrala.

## Solución de problemas

- «deny updating a hidden ref»: el espejo se está haciendo desde un checkout con refs `origin/*`; usa el clon `--mirror` limpio de los workflows.
- Pipelines de GitLab en `ci_quota_exceeded`: cuota gratuita agotada del grupo en gitlab.com; el espejo programado sigue funcionando y la CI principal corre en GitHub Actions.
- El workflow «Mirror to GitLab» dice «GITLAB_TOKEN no definido»: falta el secreto en GitHub (paso 1 de rotación).
- El espejo programado termina sin hacer nada: faltan `GITLAB_TOKEN` y/o `GH_PAT` (sin `GH_PAT` usa `GITHUB_TOKEN`, que solo puede empujar a este repo).
- Una rama borrada en un lado «resucita»: ventana de carrera entre creación+borrado antes de la primera foto que la conoce (ver nota arriba); bórrala en ambos lados.
