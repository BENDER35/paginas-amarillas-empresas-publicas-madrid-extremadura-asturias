# Registro de cambios

## [1.0.0] - 2026-12-13

Primera versión pública de esta edición «por zonas», construida sobre la estructura de los proyectos hermanos «Páginas Amarillas de las Empresas Públicas de Madrid» y «…de España por Sectores».

- Base de datos de **190 empresas y entidades públicas de tres comunidades autónomas**, en **carpetas separadas por zona** (`data/mad/`, `data/ext/`, `data/ast/`), una por cada código de 3 letras:
  - **92 entidades de Madrid** heredadas de la versión anterior (sector público autonómico y entidades municipales de Madrid), verificadas el 2026-12-11.
  - **45 entidades de Extremadura** según el Anexo I de la guía oficial de transparencia del sector público autonómico extremeño (organismos autónomos —incluidos el IEEX y el SEXPE, vigentes en juntaex.es aunque ausentes del anexo—, Universidad de Extremadura, fundaciones, consorcios y empresas públicas), verificadas el 2026-12-13.
  - **53 entidades del Principado de Asturias** según el censo del informe de la Sindicatura de Cuentas (ejercicio 2024) más los organismos de su Cuenta General 2024 (se excluye Albancia, S.L., extinguida en 2025; Ditasa consta «En liquidación»), verificadas el 2026-12-13.
- **Búsqueda por zona tecleando sus iniciales**: escribir solo `mad` (Madrid), `ext` (Extremadura), `ast` (Asturias) en el buscador filtra por esa zona; también `--zona mad`, `--zonas`, el comando interactivo `zona mad`, el desplegable «Zona» de la ventana y la carga directa de una carpeta (`--datos data/ext`). Nuevo campo `codigo_zona` en CSV/JSON (con compatibilidad de lectura del antiguo `consejeria_adscripcion`).
- Catálogo de 3 zonas en `data/zonas.csv` (+ JSON) y en [`docs/ZONAS.md`](docs/ZONAS.md); herramienta `tools/clasificar_por_zona.py` que valida todas las carpetas y regenera el consolidado `data/empresas_publicas_madrid_extremadura_asturias.csv/.json`.
- **Versión Java/Linux** (Swing + consola, Maven, Java 17+, sin dependencias externas en tiempo de ejecución) con tests JUnit 5 y `--self-test`.
- **Versión Windows .NET** (WinForms, núcleo compartido en `PaginasAmarillas.Core`, CLI .NET con `--self-test`) y publicación autocontenida para `win-x64`.
- Interfaz en **español, inglés, euskera y asturiano (bable)** en ambas versiones.
- Búsqueda insensible a acentos/mayúsculas, multi-palabra, por persona de referencia, filtros por zona/tipo/ámbito y exportación CSV/JSON con código de zona.
- README y guía didáctica en los cuatro idiomas.
- Espejo automático y bidireccional GitHub ↔ GitLab (ver `docs/MIRROR.md`) y Release con ZIP que contiene ejecutables de ambas plataformas, código fuente, datos y documentación.
