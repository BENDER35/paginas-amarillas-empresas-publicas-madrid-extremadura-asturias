# Guía didáctica — Páginas Amarillas de las Empresas Públicas de Madrid, Extremadura y Asturias

*Para aprender a usar el programa paso a paso, entender qué es una empresa pública, moverte por zonas tecleando sus 3 iniciales (`mad`, `ext`, `ast`) y practicar con ejemplos reales. Disponible también en [English](GUIA-DIDACTICA-en.md) · [Euskara](GUIA-DIDACTICA-eu.md) · [Asturianu (bable)](GUIA-DIDACTICA-ast.md).*

---

## 1. ¿Qué es una empresa pública?

Una **empresa pública** es una entidad que presta un servicio de interés general (transporte, agua, vivienda, energía…) y cuyo capital o tutela depende de una administración pública. En esta versión hay **tres ámbitos autonómicos**:

- la **Comunidad de Madrid** (metro, Canal de Isabel II, hospitales, universidades públicas…) y el **Ayuntamiento de Madrid** (EMT de autobuses, EMVS de vivienda, Mercamadrid, IFEMA…),
- la **Junta de Extremadura** (Servicio Extremeño de Salud, Universidad de Extremadura, GPEX, CEXMA…) y
- el **Principado de Asturias** (SESPA, SERIDA, Universidad de Oviedo, RTPA…).

No todas tienen la misma forma jurídica. En este programa distinguimos:

| Tipo | Ejemplo | Idea clave |
|---|---|---|
| Sociedad mercantil pública | Metro de Madrid, S.A.; Canal de Isabel II, S.A.; GPEX | Empresa como cualquier otra, pero de titularidad pública |
| Organismo autónomo / Ente público | SESPA, Servicio Madrileño de Salud, Servicio Extremeño de Salud (SES) | Organismo con personalidad propia al servicio de una administración |
| Consorcio | COGERSA, CADASA, Consorcio Regional de Transportes de Madrid | Varias administraciones colaboran en un fin, p. ej. residuos o agua |
| Fundación pública | Fundación IMDEA Energía; Fundación Canal; FUNDECYT-PCTEX | Patrimonio destinado a un fin de interés general |
| Universidad pública | Universidad Complutense; Universidad de Extremadura; Universidad de Oviedo | Docencia e investigación con financiación pública |

## 2. Las zonas: teclea sus iniciales

Los datos están en **carpetas separadas por zona**, y cada zona se abre tecleando su **código de 3 letras**: para **Mad**rid tecleas **`mad`** (como habrás adivinado 😉), para **Ext**remadura `ext`, para el Principado de **Ast**urias `ast`.

| Código | Zona | Nº | Dónde están sus datos |
|---|---|---|
| `mad` | Comunidad de Madrid | 92 | `data/mad/mad.csv` |
| `ext` | Extremadura | 45 | `data/ext/ext.csv` |
| `ast` | Principado de Asturias | 53 | `data/ast/ast.csv` |

El catálogo completo está en `data/zonas.csv` y en [`ZONAS.md`](ZONAS.md). Hay tres formas equivalentes de abrir una zona:

1. **En la ventana**, escribe solo `mad` en «Texto a buscar» — o elige `mad — Comunidad de Madrid` en el desplegable «Zona».
2. **En consola**, `--zona mad` (también vale el nombre completo).
3. **En la consola interactiva**, escribe `mad` a secas, `zona mad` o `zonas` para ver el catálogo.

> 💡 Truco: escribir **solo el código** (`mad`, `ext`, `ast`) en cualquier buscador equivale a filtrar por esa zona. Escribir `mad agua` ya no es «solo un código»: busca palabras en todos los campos.

## 3. ¿Qué datos guarda el programa?

Por cada una de las **190 entidades** el programa guarda (Madrid: Portal de Transparencia, verificadas el 2026-12-11; Extremadura: guía oficial de transparencia de la Junta de Extremadura, Anexo I, y Principado de Asturias: informe de la Sindicatura de Cuentas 2024 y Cuenta General 2024, verificadas el 2026-12-13):

- **Nombre** y **código de zona** de 3 letras (`mad`, `ext`, `ast`), más el **sector de actividad**.
- **Tipo**, **ámbito** (Comunidad de Madrid / Extremadura / Principado de Asturias) y **organismo de adscripción** (consejería o ente del que depende).
- **Contacto**: dirección, teléfono, correo electrónico y web —cuando la fuente oficial lo publica—.
- **Persona de referencia**: el titular/responsable, presidente/a o consejero/a delegado/a que nombra la ficha oficial. Si no consta, verás «Consultar organigrama oficial» y el enlace a la fuente.
- **Estado** (activa o en liquidación), **fuente oficial** (URL) y **fecha de verificación**.

> 💡 Piensa en cada entidad como una **tarjeta de visita** guardada en un cajón rotulado por zona (`mad`, `ext`, `ast`). Buscar es encontrar la tarjeta correcta; teclear `mad` es abrir directamente el cajón de Madrid.

## 4. Primera puesta en marcha

### En Linux (Java)
Necesitas Java 17 o superior. Comprueba tu versión:
```bash
java -version
```
Ejecuta el programa (desde la carpeta donde descomprimiste el ZIP):
```bash
java -jar paginas-amarillas-empresas-publicas-madrid-extremadura-asturias-1.0.0-jar-with-dependencies.jar
```
Se abre una ventana. ¡Ya está! Sin argumentos, el programa abre la ventana gráfica siempre que haya pantalla.

### En Windows (.NET)
Necesitas Windows 10/11 de 64 bits. No hace falta instalar nada más: haz doble clic en
`PaginasAmarillas-EmpresasPublicasMadExtAst.exe` (versión autónoma de la release «todo en uno»).

## 5. Buscar paso a paso (ventana gráfica)

1. **Escribe en «Texto a buscar»** una palabra: `metro`, `agua`, `vivien`, `IMDEA`… — o solo el código de una zona: `mad`, `ext`, `ast`…
   - Da igual que pongas acentos o mayúsculas: `television` encuentra «Radio Televisión Madrid».
   - Si escribes varias palabras (`canal agua`), deben aparecer **todas** (en cualquier campo).
2. **Filtra** con los desplegables «Zona», «Tipo» y «Ámbito» (p. ej. Zona = *ast — Principado de Asturias*, Tipo = *Fundación*).
3. **Pulsa una empresa** de la lista: abajo verás su ficha completa con código de zona, teléfono, correo, persona de referencia, fuente oficial y fecha de verificación.
4. **Exportar…** guarda la lista visible en un fichero CSV o JSON (con la columna `codigo_zona`) para usarla en una hoja de cálculo.

### Ejemplos guiados
- 🔎 Escribir `mad` → las 92 entidades madrileñas (Metro de Madrid, Canal de Isabel II, hospitales, universidades…).
- 🔎 Escribir `ext` → las 45 entidades extremeñas: Servicio Extremeño de Salud, Universidad de Extremadura, GPEX, CEXMA, FUNDECYT-PCTEX…
- 🔎 Escribir `ast` → las 53 entidades asturianas: SESPA, SERIDA, Universidad de Oviedo, RTPA, COGERSA…
- 🔎 Buscar `metro` → Metro de Madrid, S.A. — teléfono 91 379 88 00, persona de referencia según la ficha.
- 🔎 Buscar `canal agua` → Canal de Isabel II (ente público y sociedad), Canal Extensia, Canal Gestión Lanzarote y Fundación Canal.
- 🔎 Filtrar Tipo = *Universidad pública* → las ocho universidades públicas: seis madrileñas, la de Extremadura y la de Oviedo.

## 6. Buscar desde la consola (también vale en Windows)

La consola es como la ventana pero escribiendo órdenes. Es muy útil para repetir búsquedas o guardar resultados.

```bash
# Java (Linux/macOS/Windows)
java -jar paginas.jar --zona mad --detalle      # la zona de Madrid, con ficha
java -jar paginas.jar --zona ext               # la zona de Extremadura
java -jar paginas.jar --zonas                 # las 3 zonas y su nº de entidades
java -jar paginas.jar --buscar mad               # «mad» a secas = zona de Madrid
java -jar paginas.jar --buscar "canal agua" --detalle
java -jar paginas.jar --persona "Jorge Rodrigo"
java -jar paginas.jar --listar --tipo "Fundación" --zona ast
java -jar paginas.jar --datos data/mad --listar   # cargar directamente una carpeta de zona
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --cli                      # consola interactiva: mad | zona mad | zonas | …
java -jar paginas.jar --ayuda                    # ver todas las opciones
```

```powershell
# Windows (.NET consola, incluida en el código fuente)
.\PaginasAmarillas.Cli.exe --zona mad --detalle
```
Nota: en la ventana de Windows (.exe gráfico) no hace falta consola; la versión de consola .NET comparte la misma lógica y sirve para pruebas y automatización.

**Consola interactiva:** al ejecutarla sin búsqueda muestra el indicador `buscar>`. Escribe:
```
mad
zona ext
zonas
buscar metro
listar
ayuda
salir
```

## 7. Cambiar el idioma

La interfaz está en **cuatro idiomas**. En la ventana, usa el selector «Idioma». En la consola:
```bash
java -jar paginas.jar --buscar metro --idioma en     # English
java -jar paginas.jar --buscar metro --idioma eu     # Euskara
java -jar paginas.jar --buscar metro --idioma ast    # Asturianu (bable)
java -jar paginas.jar --buscar metro --idioma es     # Español (por defecto)
```

## 8. Entender la ficha de una empresa

Ejemplo (Metro de Madrid, S.A., zona `mad`):
- **Código de zona** `mad — Transporte ferroviario urbano` · **Tipo** Sociedad mercantil pública · **Ámbito** Comunidad de Madrid
- **Organismo de adscripción** Consejería de Vivienda, Transportes e Infraestructuras.
- **Teléfono** 91 379 88 00 · **Dirección** Avda Asturias, 4. 28029 Madrid
- **Persona de referencia**: Jorge Rodrigo Domínguez (presidente del consejo de administración, según la ficha oficial).
- **Fuente oficial**: el enlace a la ficha (Portal de Transparencia u organismo autonómico correspondiente). **Pulsa siempre esa fuente** para confirmar que el dato sigue vigente.

## 9. Privacidad y buen uso (importante)

- Las personas citadas son **responsables públicos** (altos cargos o titulares) según fichas oficiales públicas: no se incluyen teléfonos ni correos personales.
- Los datos son una **fotografía** (Madrid: 2026-12-11; Extremadura y Asturias: 2026-12-13). Los cargos y teléfonos cambian: verifica en la fuente enlazada antes de usar un dato para gestiones oficiales, contratación o envíos.
- El programa funciona **sin conexión**: todo el trabajo (buscar, filtrar, exportar) ocurre en tu ordenador. Solo la actualización de datos consulta internet.

## 10. Para curiosos: compilar y comprobar que todo funciona

```bash
java -jar paginas.jar --self-test        # 15 comprobaciones automáticas (versión Java)
# En .NET:
PaginasAmarillas.Cli --self-test         # las mismas 15 comprobaciones
cd java && mvn test                      # tests JUnit 5 de la versión Java
python3 tools/clasificar_por_zona.py --check   # validar las 3 carpetas por zona
```

Si algo falla, el programa termina con un código distinto de cero y un mensaje que explica qué pasó (por ejemplo, si no encuentra el fichero de datos te sugiere `--datos <ruta>` o la variable `PAGINAS_AMARILLAS_DATOS`).

## 11. Actualizar los datos

Cada zona vive en su carpeta `data/<cod>/<cod>.csv`. Para **añadir o corregir** una entidad, edítala en el CSV de su zona (respetando el `codigo_zona` de la carpeta) y regenera el consolidado:

```bash
python3 tools/clasificar_por_zona.py           # valida todas las carpetas y regenera data/empresas_publicas_madrid_extremadura_asturias.csv/.json
python3 tools/clasificar_por_zona.py --check   # solo validar (también lo ejecuta la CI)
```

Las dos aplicaciones (Java y .NET) leen **ese mismo consolidado**, así que una sola actualización sirve para ambas. Y si borras el consolidado, ambos programas saben leer directamente las carpetas por zona (`data/mad/mad.csv`, …).

## 12. Ejercicios propuestos

1. Escribe solo `mad` en el buscador. ¿Cuántas entidades hay? ¿Y si escribes `ext` o `ast`?
2. Escribe `ext` y encuentra la Universidad de Extremadura y GPEX. ¿Qué tipo de entidades son?
3. Encuentra el teléfono de Metro de Madrid. ¿En qué zona y ámbito está? ¿Y el SESPA (zona `ast`)?
4. Busca «IMDEA» y ordena mentalmente qué institutos aparecen. ¿Qué tipo de entidades son y de qué zona son?
5. Busca por persona: ¿qué empresas tienen a Jorge Rodrigo Domínguez como titular/presidente según su ficha?
6. Exporta a CSV todas las fundaciones de la zona `ast` (`--zona ast --tipo Fundación --exportar fundaciones_ast.csv`) y ábrelo en tu hoja de cálculo.
7. Cambia el idioma a euskera o asturiano y repite la búsqueda `mad`. ¿Encuentra lo mismo? (Sí: los datos no cambian, solo la interfaz; el código `mad` funciona en todos los idiomas.)
8. Compila la versión Java desde el código (`cd java && mvn package`) y ejecuta `--self-test` sobre tu propio JAR.

## 13. Dónde está cada cosa

| Carpeta | Contenido |
|---|---|
| `data/<cod>/` | Datos por zona (`mad`, `ext`, `ast`), una carpeta por zona con su CSV y JSON |
| `data/zonas.csv` | Catálogo código → zona → carpeta |
| `data/empresas_publicas_madrid_extremadura_asturias.csv` | Consolidado generado (no editar a mano) |
| `java/` | Programa para Linux (Java/Swing + consola) |
| `dotnet/PaginasAmarillas.Windows/` | Programa para Windows (.NET/WinForms) |
| `dotnet/PaginasAmarillas.Core/` | Lógica común (buscador por zona, idiomas, pruebas) |
| `dotnet/PaginasAmarillas.Cli/` | Consola .NET (útil para pruebas) |
| `tools/clasificar_por_zona.py` | Valida las carpetas por zona y regenera el consolidado |
| `docs/` | Esta guía, los README en los cuatro idiomas y el catálogo de zonas |

¡A buscar por zonas! 🟡 — teclea `mad` y empieza.
