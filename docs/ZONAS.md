# Zonas — catálogo de carpetas por zona

Los datos viven en **carpetas separadas por zona**, nombradas con el código de 3 letras que se teclea en el buscador: las primeras tres letras del nombre de la zona, sin acentos.

| Código | Zona | Nº entidades | Datos |
|---|---|---:|---|
| `mad` | Comunidad de Madrid | 92 | `data/mad/mad.csv` · `data/mad/mad.json` |
| `ext` | Extremadura | 45 | `data/ext/ext.csv` · `data/ext/ext.json` |
| `ast` | Principado de Asturias | 53 | `data/ast/ast.csv` · `data/ast/ast.json` |

**Total: 190 entidades.**

El catálogo máquina está en [`data/zonas.csv`](../data/zonas.csv) (y su JSON generado, `data/zonas.json`). Cada carpeta de zona incluye un `README.md` breve.

## Cómo se abre una zona tecleando sus iniciales

Hay tres formas equivalentes, y todas aceptan el código (`mad`), el nombre completo (`Extremadura`, `Asturias`, `Madrid`) o la etiqueta del desplegable (`mad — Comunidad de Madrid`):

1. **Ventana gráfica:** escribe solo `mad` en «Texto a buscar», o elige `mad — Comunidad de Madrid` en el desplegable «Zona».
2. **Consola:** `--zona mad` (o `--zona=ext`).
3. **Consola interactiva:** escribe `mad` a secas, `zona mad` o `zonas` para ver el catálogo con el número de entidades de cada zona.

> 💡 Truco: escribir **solo el código** (`mad`, `ext`, `ast`) en cualquier buscador equivale a filtrar por esa zona. Escribir `mad agua` ya no es «solo un código»: busca palabras en todos los campos.

## Procedencia de los datos

| Zona | Fuente oficial | Fecha de verificación de las fichas |
|---|---|---|
| `mad` | Portal de Transparencia de la Comunidad de Madrid — Sector Público Autonómico (Ley de Presupuestos 2026); entidades municipales de Madrid | 2026-12-11 |
| `ext` | Guía de obligaciones de publicidad activa del sector público autonómico de Extremadura (Junta de Extremadura), Anexo I; más IEEX y SEXPE, vigentes en juntaex.es | 2026-12-13 |
| `ast` | Informe de la Sindicatura de Cuentas del Principado de Asturias, ejercicio 2024 (censo del SPA) + organismos de la Cuenta General 2024 en el Portal de Transparencia | 2026-12-13 |

Los campos que la fuente oficial no publica quedan en blanco: no se inventan teléfonos, correos ni personas de referencia.

## Actualizar los datos

Edita el CSV de la zona correspondiente (`data/<cod>/<cod>.csv`, respetando el `codigo_zona` de la carpeta; los `id` son únicos y correlativos: Madrid 1-92, Extremadura 93-137, Asturias 138-190) y regenera el consolidado:

```bash
python3 tools/clasificar_por_zona.py           # valida las 3 carpetas y regenera el consolidado
python3 tools/clasificar_por_zona.py --check   # solo validar (también lo ejecuta la CI)
```

El consolidado `data/empresas_publicas_madrid_extremadura_asturias.csv/.json` es **generado**: no lo edites a mano. Ambas aplicaciones (Java y .NET) leen ese consolidado y, si no existe, saben cargar directamente las carpetas por zona.
