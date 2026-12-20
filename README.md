# Páginas Amarillas de las Empresas Públicas de Madrid, Extremadura y Asturias

> Buscador de **datos de contacto** (teléfono, correo, dirección, web) y **personas de referencia** (titular, presidente/a, consejero/a delegado/a) de empresas públicas **de Madrid, Extremadura y el Principado de Asturias**, organizadas en **carpetas separadas por zona**.
>
> ✏️ **Teclea las iniciales de la zona:** para **Mad**rid teclea **`mad`** (como habrás adivinado 😉), para **Ext**remadura `ext`, para el Principado de **Ast**urias `ast`. El código de 3 letras abre directamente la carpeta de esa zona: `data/mad/`, `data/ext/`, `data/ast/`.
>
> 🌐 GitHub: [BENDER35/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias) ·
> 🦊 GitLab (espejo): [BENDER_5000/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias](https://gitlab.com/BENDER_5000/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias) ·
> 📦 Release con ZIP: [v1.0.0](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias/releases/tag/v1.0.0)

📖 **Idiomas / Languages / Hizkuntzak / Idiomes:** [English](docs/README.en.md) · [Euskara](docs/README.eu.md) · [Asturianu (bable)](docs/README.ast.md)

🪜 **Guía didáctica:** [Español](docs/GUIA-DIDACTICA-es.md) · [English](docs/GUIA-DIDACTICA-en.md) · [Euskara](docs/GUIA-DIDACTICA-eu.md) · [Asturianu](docs/GUIA-DIDACTICA-ast.md) — pensada para aprender paso a paso, con ejemplos y ejercicios.

---

## ¿Qué es?

La misma idea que las «Páginas Amarillas de las Empresas Públicas de Madrid» y que la edición «por sectores», pero **esta vez las entidades públicas de tres comunidades autónomas**, **en carpetas separadas por zona**:

- **190 entidades** en total:
  - **92 de la Comunidad de Madrid** (incluidas las municipales madrileñas y las seis universidades públicas), heredadas de la versión anterior y verificadas el 2026-12-11.
  - **45 de Extremadura**, según el Anexo I de la guía oficial de transparencia del sector público autonómico extremeño (organismos autónomos, universidad, fundaciones, consorcios y empresas públicas), verificadas el 2026-12-13.
  - **53 del Principado de Asturias**, según el censo del sector público autonómico del informe de la Sindicatura de Cuentas (ejercicio 2024) y los organismos de su Cuenta General 2024, verificadas el 2026-12-13.
- Cada entidad tiene su `codigo_zona` de **3 letras** y vive en su carpeta: p. ej. la Universidad de Extremadura está en [`data/ext/`](data/ext) porque `ext` son las iniciales de **Ext**remadura; el SESPA está en [`data/ast/`](data/ast).
- Incluye, por entidad: nombre, código y nombre de zona, tipo jurídico, ámbito (Comunidad de Madrid / Extremadura / Principado de Asturias), sector de actividad, organismo de adscripción, dirección, teléfono, correo, web, **persona de referencia** cuando la ficha oficial la nombra, estado, URL de la fuente oficial y fecha de verificación. Cuando un dato no consta en la ficha, el campo queda en blanco y el programa enlaza a la fuente oficial: **no se inventan teléfonos ni cargos**.

### Las 3 zonas (teclea sus 3 iniciales)

| Código | Zona | Nº | Carpeta |
|---|---|---:|---|
| `mad` | Comunidad de Madrid | 92 | [`data/mad/`](data/mad) |
| `ext` | Extremadura | 45 | [`data/ext/`](data/ext) |
| `ast` | Principado de Asturias | 53 | [`data/ast/`](data/ast) |

Catálogo completo en [`data/zonas.csv`](data/zonas.csv) y en [`docs/ZONAS.md`](docs/ZONAS.md).

## Versiones

| Plataforma | Tecnología | Cómo se ejecuta |
|---|---|---|
| 🐧 **Linux** (también macOS/Windows) | **Java 17+** (Swing + consola, sin dependencias externas) | `java -jar paginas-amarillas-empresas-publicas-madrid-extremadura-asturias-1.0.0-jar-with-dependencies.jar` |
| 🪟 **Windows** | **.NET 10 / WinForms** (`.exe` único autónomo en la release) | Doble clic en `PaginasAmarillas-EmpresasPublicasMadExtAst.exe` |
| Consola .NET (pruebas y automatización) | .NET 10 | `dotnet run --project dotnet/PaginasAmarillas.Cli -- --zona mad` |

Ambas interfaces son **idénticas en funciones** y comparten la misma base de datos: [`data/empresas_publicas_madrid_extremadura_asturias.csv`](data/empresas_publicas_madrid_extremadura_asturias.csv) (y su versión JSON), generada desde las carpetas por zona.

## Uso rápido

### Teclear la zona: `mad`, `ext`, `ast`

Hay tres formas de abrir una zona tecleando sus iniciales, y todas equivalen:

1. **En la ventana gráfica**, escribe solo `mad` en «Texto a buscar» —o elige `mad — Comunidad de Madrid` en el desplegable «Zona»— y verás las 92 entidades madrileñas con su ficha.
2. **En consola**, `--zona mad` (acepta también el nombre completo, p. ej. `--zona Extremadura` o `--zona Asturias`, y la etiqueta `mad — Comunidad de Madrid`):
   ```bash
   java -jar paginas.jar --zona mad --detalle
   java -jar paginas.jar --zona ext
   java -jar paginas.jar --zonas              # lista las 3 zonas con su nº de entidades
   ```
3. **En la consola interactiva**, escribe `mad` a secas, `zona mad` o `zonas`.

Y, como siempre, puedes buscar por cualquier texto (sin importar acentos ni mayúsculas) y exportar a CSV/JSON —la exportación incluye la columna `codigo_zona`—:

```bash
java -jar paginas.jar --buscar "canal agua" --detalle   # varias palabras = todas deben coincidir
java -jar paginas.jar --persona "Jorge Rodrigo"         # buscar solo entre personas de referencia
java -jar paginas.jar --listar --tipo "Fundación" --zona ast --idioma eu
java -jar paginas.jar --datos data/ext --listar         # cargar directamente una carpeta de zona
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --self-test                       # pruebas automáticas
java -jar paginas.jar --cli                             # consola interactiva: buscar <texto> | mad | zona mad | zonas | listar | salir
```
En .NET los comandos son los mismos (`PaginasAmarillas.Cli --zona mad`).

🌍 La interfaz está en **español, inglés, euskera y asturiano (bable)** (`--idioma es|en|eu|ast` o el selector de la ventana).

## Datos y cómo actualizarlos

- **Madrid:** las 92 entidades de la versión anterior, extraídas del [Portal de Transparencia de la Comunidad de Madrid (Sector Público Autonómico, Ley de Presupuestos 2026)](https://www.comunidad.madrid/transparencia/organizacion-recursos/sector-publico-autonomico) y verificadas el 2026-12-11. Se incluye el sector público autonómico madrileño y las entidades municipales de Madrid; no la administración general ni la Asamblea.
- **Extremadura:** las 45 entidades del **Anexo I** de la [Guía de obligaciones de publicidad activa del sector público autonómico de Extremadura](https://www.juntaex.es/w/guia-obligaciones-publicidad-activa) (Junta de Extremadura), más el Instituto de Estadística de Extremadura (IEEX) y el Servicio Extremeño de Empleo (SEXPE), organismos vigentes en juntaex.es aunque ausentes de ese anexo. Verificadas el 2026-12-13; los campos que la guía no publica (teléfono, persona…) quedan en blanco.
- **Principado de Asturias:** censo del [informe de la Sindicatura de Cuentas, ejercicio 2024](https://sindicastur.es/informe/2026-176/) (sector público autonómico no integrado en la Cuenta General: empresas, entes, entidades, fundaciones y Universidad de Oviedo) más los organismos de la [Cuenta General 2024](https://transparencia.asturias.es/economica/presupuestos-cuentas/cuentas-organismos) publicados en el Portal de Transparencia. Se excluye Albancia, S.L. (extinguida definitivamente en 2025) y las participaciones no mayoritarias. Ditasa consta «En liquidación». Verificadas el 2026-12-13.
- **Añadir o corregir una entidad:** edítala en el CSV de su zona (`data/<cod>/<cod>.csv`, respetando el `codigo_zona` de la carpeta) y regenera el consolidado:
  ```bash
  python3 tools/clasificar_por_zona.py           # valida todas las carpetas y regenera data/empresas_publicas_madrid_extremadura_asturias.csv/.json
  python3 tools/clasificar_por_zona.py --check   # solo validar (también x CI)
  ```
- ⚠️ Los cargos y teléfonos cambian: **verifica siempre el dato en la web/fuente oficial enlazada** antes de un uso profesional o jurídico. Las personas citadas son responsables públicos según su ficha oficial a la fecha indicada.

## Compilar desde el código

```bash
# Java (Linux)
cd java && mvn package        # genera target/*-jar-with-dependencies.jar y ejecuta los tests JUnit 5

# .NET (Windows) — sin dependencias más allá del SDK de .NET 10
cd dotnet && dotnet build PaginasAmarillasEmpresasPublicasMadridExtremaduraAsturias.slnx
dotnet publish PaginasAmarillas.Windows -c Release -r win-x64 --self-contained true -p:PublishSingleFile=true
```

## Estructura del proyecto

```
├── data/                     # Base de datos POR ZONAS — única fuente, compartida
│   ├── zonas.csv             # Catálogo: código (3 letras) -> zona -> carpeta
│   ├── mad/  ext/  ast/      # Una carpeta por zona, con su <cod>.csv y <cod>.json (+ README)
│   └── empresas_publicas_madrid_extremadura_asturias.csv/.json   # Consolidado generado (no editar a mano)
├── java/                     # Versión Java/Linux (Swing + consola, Maven)
├── dotnet/
│   ├── PaginasAmarillas.Core/    # Lógica común: modelo, buscador por zona, CSV, idiomas, pruebas
│   ├── PaginasAmarillas.Windows/ # Ventana para Windows (WinForms)
│   └── PaginasAmarillas.Cli/     # Consola .NET (misma lógica; permite probar en cualquier SO)
├── tools/                    # clasificar_por_zona.py: valida carpetas y regenera el consolidado
├── scripts/                  # Compilación de la release en ZIP y espejo programado
└── docs/                     # README y guía didáctica en es/en/eu/ast, catálogo de zonas y espejo GitHub↔GitLab
```

## Pruebas

Ambas versiones incluyen `--self-test` (carga de datos, que `mad` a secas filtra la zona de Madrid, `ext` la de Extremadura, búsquedas con/sin acentos, multi-palabra, por persona, filtros por zona/tipo/ámbito y exportación CSV/JSON con código de zona e idiomas). La versión Java además tiene tests JUnit 5 (`mvn test`). En GitHub Actions y GitLab CI se recompilan ambas versiones en cada push.

## Espejo GitHub ↔ GitLab

El repositorio vive en GitHub y se **espeja automáticamente en GitLab en ambas direcciones** (push a GitHub → GitLab al instante; GitLab → GitHub con un espejo programado cada 10 minutos en GitHub Actions, más el job de CI de respaldo). Detalles y rotación de tokens en [`docs/MIRROR.md`](docs/MIRROR.md).

## Licencia y datos

Código bajo licencia **MIT** (ver [`LICENSE`](LICENSE)). Los datos proceden de portales oficiales (Comunidad de Madrid, Junta de Extremadura, Principado de Asturias y Sindicatura de Cuentas); úsalos verificando la fuente enlazada en la ficha de cada empresa.

---

## Aviso legal

- **Carácter no oficial:** Este proyecto es una iniciativa ciudadana e informativa, sin vinculación con la administración, organismo o empresa cuyos datos se recopilan. No es un canal oficial de atención ni de tramitación.
- **Veracidad y actualización:** Los datos proceden de fuentes públicas y oficiales cuando así se indica, pero pueden contener errores o quedar desactualizados sin previo aviso. Verifica siempre la información en la fuente oficial antes de cualquier uso oficial o relevante.
- **Datos personales:** Solo se incluyen datos de contacto públicos (cargos, teléfonos de centralita/servicios y webs institucionales). Si eres una persona afectada y quieres solicitar la corrección, actualización o eliminación de tus datos, abre un *issue* en este repositorio o contacta con la persona titular del proyecto. El tratamiento se realiza conforme al Reglamento (UE) 2016/679 (RGPD) y la Ley Orgánica 3/2018 (LOPDGDD).
- **Propiedad intelectual y reutilización:** El código se distribuye bajo la licencia indicada en `LICENSE`, si existe. Los datos y contenidos de terceros pertenecen a sus respectivos titulares y deben reutilizarse respetando las condiciones publicadas por cada fuente (por ejemplo, términos de *open data* o licencia ODbL cuando proceda).
- **Responsabilidad:** La persona autora no responde del uso que se haga de la información ni de los daños derivados de decisiones tomadas basándose en ella, ni de los contenidos de los sitios enlazados. El uso de este proyecto implica aceptar este aviso.

<!-- email-linkedin-v1.1.0 -->
## Búsqueda por correo y LinkedIn (v1.1.0, 2026-12-13)

Todas las bases de datos de esta serie aceptan búsqueda por correo electrónico y por cuenta de LinkedIn. Herramienta común sin dependencias:

```bash
python3 buscar_contactos.py --email texto
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` indica el estado de cada correo (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contiene la página corporativa verificada cuando existe. Detalle por repositorio: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.

---

## Versión para Linux de bajos recursos / equipos antiguos (release aparte)

Se publica una release separada **`v2026.12.20-lowres`** pensada para equipos con pocos recursos o hardware antiguo.

### Qué incluye (cuando aplica)
- `*-lowres-linux-x86_64.zip` / `.tar.gz`: paquete portable para Linux (incluye scripts `.py`/`.sh`, `.jar` Java si existe, y datos). Funciona en PCs antiguos con Linux 32/64-bit y pocos recursos.
- `*_lowres_amd64.deb`: paquete Debian/Ubuntu (amd64) que instala el contenido en `/opt/<app>/` y un lanzador en `/usr/local/bin/`.
- Para repos con Java: se incluye JAR ejecutable (`java -jar ...`) compatible con JRE 8+ (apto para equipos antiguos).
- Para repos con Python: script ejecutable con Python 3 (sin dependencias pesadas).
- Para repos con .NET: se incluye código fuente y se recomienda la build framework-dependent para bajo consumo; binarios self-contained solo en arquitecturas soportadas.

### Recomendaciones para equipos antiguos / bajos recursos
- Linux: usar el `.deb` o el `.tar.gz` portable. Preferir el JAR/script (mínimo consumo de RAM).
- Windows antiguo: usar el `.jar` con JRE 8+ o el `.exe` si se incluye.
- Evitar ejecutar varias búsquedas en paralelo; usar `--help` para opciones de límite.
- No requiere GPU ni servicios en segundo plano.
