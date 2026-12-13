# Teaching guide — Yellow Pages of the Public Companies of Madrid, Extremadura and Asturias

*Learn to use the program step by step, understand what a public company is, and practise with real examples. Also in [Español](GUIA-DIDACTICA-es.md) · [Euskara](GUIA-DIDACTICA-eu.md) · [Asturianu (bable)](GUIA-DIDACTICA-ast.md).*

---

## 1. What is a public company?

A **public company** provides a service of general interest (transport, water, housing…) and its capital or supervision belongs to a public administration. In this version there are **three scopes**:

- the **Community of Madrid** (Metro, Canal de Isabel II, hospitals, public universities…) and the **Madrid City Council** (EMT buses, EMVS housing, Mercamadrid, IFEMA…),
- the **Junta de Extremadura** (Regional Health Service —SES—, University of Extremadura, GPEX, CEXMA…) and
- the **Principality of Asturias** (SESPA, SERIDA, University of Oviedo, RTPA…).

They come in several legal forms, which this program distinguishes:

| Type | Example | Key idea |
|---|---|---|
| Public company | Metro de Madrid, S.A.; Canal de Isabel II, S.A.; GPEX | A company like any other, but publicly owned |
| Autonomous body / Public entity | SESPA, Madrid Regional Health Service, SES (Extremadura) | A body with its own legal personality serving an administration |
| Consortium | COGERSA, CADASA, Madrid Regional Transport Consortium | Several administrations collaborate on one purpose, e.g. waste or water |
| Public foundation | Fundación IMDEA Energía; Fundación Canal | Assets dedicated to a purpose of general interest |
| Public university | Universidad Complutense; University of Extremadura; University of Oviedo | Teaching and research with public funding |

## 2. What data does the program store?

For each of the **190 entities** (Madrid: Transparency Portal, verified 2026-12-11; Extremadura: Junta de Extremadura transparency guide, Annex I; Asturias: Sindicatura de Cuentas 2024 report and 2024 General Account, verified 2026-12-13):

- **Name** and 3-letter **zone code** (`mad`, `ext`, `ast`), plus **sector of activity**.
- **Type**, **scope** (Community of Madrid / Extremadura / Principality of Asturias) and **parent body** (regional department or body it belongs to).
- **Contact details**: address, phone, email and website —when the official record publishes them—.
- **Reference person**: the holder/responsible person, president or managing director named in the official record. If none is listed, you will see “Consultar organigrama oficial” (check the official organigram) and the source link.
- **Status** (active or being wound up), **official source** (URL) and **verification date**.

> 💡 Think of each entity as a **business card** in a drawer labelled by zone (`mad`, `ext`, `ast`). Searching is finding the right card; typing `mad` opens the Madrid drawer directly.

## Zones: type their initials

Data live in **separate folders per zone**, and each zone opens by typing its **3-letter code**: for **Mad**rid type **`mad`** (as you surely guessed 😉), for **Ext**remadura `ext`, for the Principality of **Ast**urias `ast`.

| Code | Zone | Nº | Its data |
|---|---|---|
| `mad` | Community of Madrid | 92 | `data/mad/mad.csv` |
| `ext` | Extremadura | 45 | `data/ext/ext.csv` |
| `ast` | Principality of Asturias | 53 | `data/ast/ast.csv` |

Full catalogue in `data/zonas.csv` and [`ZONAS.md`](ZONAS.md). Three equivalent ways to open a zone: (1) type just `mad` in the window's search box — or pick `mad — Comunidad de Madrid` in the “Zone” dropdown; (2) `--zona mad` in the console (the full name also works); (3) bare `mad`, `zona mad` or `zonas` in the interactive console.

> 💡 Typing **only the code** (`mad`, `ext`, `ast`) anywhere filters by that zone. `mad agua` is no longer “just a code”: it searches words in every field.

## 3. First run

### On Linux (Java)
You need Java 17 or newer (`java -version` to check). From the folder where you unzipped the release:
```bash
java -jar paginas-amarillas-empresas-publicas-madrid-extremadura-asturias-1.0.0-jar-with-dependencies.jar
```
A window opens. With no arguments the program always opens the graphical window.

### On Windows (.NET)
64-bit Windows 10/11; nothing else to install: double-click `PaginasAmarillas-EmpresasPublicasMadExtAst.exe` (the release's all-in-one self-contained build).

## 4. Searching step by step (graphical window)

1. **Type a word** in “Text to search”: `metro`, `agua`, `vivien`, `IMDEA`… — or just a zone code: `mad`, `ext`, `ast`…
   - Accents and capitals don't matter: `television` finds “Radio Televisión Madrid”.
   - With several words (`canal agua`) **all** of them must appear (in any field).
2. **Filter** with the “Zone”, “Type” and “Scope” dropdowns (e.g. Zone = *ast — Principado de Asturias*, Type = *Fundación*).
3. **Click a company** in the list: below you will see its full card — phone, email, reference person, official source, verification date.
4. **Export…** saves the visible list as a CSV or JSON file for a spreadsheet.

Guided examples: 🔎 `mad` → the 92 Madrid entities (Metro de Madrid, Canal de Isabel II, hospitals, universities…). 🔎 `ext` → the 45 Extremadura entities: Regional Health Service (SES), University of Extremadura, GPEX, CEXMA, FUNDECYT-PCTEX… 🔎 `ast` → the 53 Asturian entities: SESPA, SERIDA, University of Oviedo, RTPA, COGERSA… 🔎 `metro` → Metro de Madrid, S.A. (91 379 88 00). 🔎 `canal agua` → Canal de Isabel II (public body and company), Canal Extensia, Canal Gestión Lanzarote, Fundación Canal. 🔎 Type = *Universidad pública* → the eight public universities: six in Madrid, Extremadura's and Oviedo's.

## 5. Searching from the console

```bash
java -jar paginas.jar --zona mad --detalle            # the Madrid zone, full cards
java -jar paginas.jar --zona ext                    # the Extremadura zone
java -jar paginas.jar --zonas                      # the 3 zones and their counts
java -jar paginas.jar --buscar mad                    # bare `mad` = Madrid zone
java -jar paginas.jar --buscar "canal agua" --detalle   # all words must match, full cards
java -jar paginas.jar --persona "Jorge Rodrigo"         # reference persons only
java -jar paginas.jar --listar --tipo "Fundación" --zona ast  # list, filtered by type and zone
java -jar paginas.jar --datos data/mad --listar       # load a zone folder directly
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --cli                             # interactive console: mad | zona mad | zonas | buscar/listar/ayuda/salir
java -jar paginas.jar --ayuda                           # all options
```
The .NET console (`PaginasAmarillas.Cli`) accepts exactly the same options and shares the logic of the Windows window; it is handy for tests and automation.

## 6. Changing the language

The interface exists in **four languages**. In the window use the “Language” selector; in the console: `--idioma es|en|eu|ast` (Spanish, English, Basque, Asturian/bable).

## 7. Reading a company card

Example (Metro de Madrid, S.A., zone `mad`): Zone code `mad — urban rail transport` · Type = public company · Scope = Community of Madrid · Parent body = Ministry of Housing, Transport and Infrastructure · Phone 91 379 88 00 · Address Avda Asturias, 4, 28029 Madrid · Reference person as named in the official record · **Official source**: link to its Transparency Portal record — **always check that source** to confirm the data is still current.

## 8. Privacy and good practice

- Named people are **public officials** (holders/senior officers) from public official records: no personal phones or emails are included.
- The data are a **snapshot** (State: 2026-12-13; Madrid: 2026-12-11). Roles and phone numbers change: verify at the linked source before using a detail for official procedures, procurement or mailings.
- The program works **offline**: searching, filtering and exporting happen on your computer. Only updating the data uses the internet.

## 9. For the curious: building and self-checks

```bash
java -jar paginas.jar --self-test     # 15 automatic checks (Java version)
PaginasAmarillas.Cli --self-test      # the same 10 checks (.NET)
cd java && mvn test                   # JUnit 5 tests
```
If something fails, the exit code is non-zero and the message explains what happened (e.g. a missing data file suggests `--datos <path>` or the `PAGINAS_AMARILLAS_DATOS` variable).

## 10. Updating the data

Each zone lives in its own folder `data/<cod>/<cod>.csv`. To **add or fix** an entity, edit it in its zone CSV (keeping the folder's `codigo_zona`) and regenerate the consolidated file:

```bash
python3 tools/clasificar_por_zona.py           # validates every folder and regenerates data/empresas_publicas_madrid_extremadura_asturias.csv/.json
python3 tools/clasificar_por_zona.py --check   # validate only (CI does this too)
```

Both applications (Java and .NET) read **that same consolidated file**, so one refresh serves both. And if you delete the consolidated file, both programs fall back to reading the per-zone folders directly (`data/mad/mad.csv`, …).

## 11. Suggested exercises

1. Type just `mad` in the search box. How many entities are there? And with `ext` or `ast`?
2. Type `ext` and find the University of Extremadura and GPEX. What type of entities are they?
3. Find Metro de Madrid's phone number. Which zone and scope is it in? And SESPA (zone `ast`)?
2. Search `IMDEA` and list the institutes that appear. What type of entities are they?
3. Search by person: which companies have Jorge Rodrigo Domínguez as holder/president in their record?
4. Export all foundations in zone `ast` to CSV (`--zona ast --tipo Fundación --exportar fundaciones_ast.csv`) and open it in a spreadsheet.
5. Switch the interface to Basque or Asturian and repeat the `mad` search. Same results? (Yes: data do not change, only the interface; the `mad` code works in every language.)
6. Build the Java version from source (`cd java && mvn package`) and run `--self-test` on your own JAR.

## 12. Where everything lives

| Folder | Contents |
|---|---|
| `data/<cod>/` | Data by zone — one folder per zone with its CSV and JSON |
| `data/zonas.csv` | Catalogue code → zone → folder |
| `data/empresas_publicas_madrid_extremadura_asturias.csv` | Generated consolidated file (do not edit by hand) |
| `java/` | Linux program (Java/Swing + console) |
| `dotnet/PaginasAmarillas.Windows/` | Windows program (.NET/WinForms) |
| `dotnet/PaginasAmarillas.Core/` | Shared logic (search, languages, tests) |
| `dotnet/PaginasAmarillas.Cli/` | .NET console (handy for testing) |
| `tools/clasificar_por_zona.py` | Validates the zone folders and regenerates the consolidated file |
| `docs/` | This guide and the four READMEs |

Happy zone searching! 🟡 — type `mad` and start.
