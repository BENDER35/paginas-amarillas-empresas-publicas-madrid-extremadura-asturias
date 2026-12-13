# Yellow Pages of the Public Companies of Madrid, Extremadura and Asturias

> Search contact details (phone, email, address, website) and reference people (head, president, managing director) of public bodies **in Madrid, Extremadura and the Principality of Asturias**, organised in **separate folders by zone**.
>
> ✏️ **Type the zone's initials:** for **Mad**rid type **`mad`** (as you surely guessed 😉), for **Ext**remadura `ext`, for the Principality of **Ast**urias `ast`. The 3-letter code opens that zone's folder directly: `data/mad/`, `data/ext/`, `data/ast/`.
>
> 🌐 GitHub: [BENDER35/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias) · 🦊 GitLab mirror: [BENDER_5000/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias](https://gitlab.com/BENDER_5000/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias) · 📦 Release ZIP: [v1.0.0](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias/releases/tag/v1.0.0)
>
> 🌍 [Español](../README.md) · [Euskara](README.eu.md) · [Asturianu (bable)](README.ast.md) — 🪜 Teaching guide: [English](GUIA-DIDACTICA-en.md)

## What is it?

The same idea as the “Yellow Pages of Madrid's Public Companies” and the “by sector” edition, but **this time the public bodies of three autonomous communities**, in **separate folders per zone**:

- **190 entities** in total:
  - **92 from the Community of Madrid** (including Madrid's municipal bodies and its six public universities), inherited from the previous version, verified on 2026-12-11.
  - **45 from Extremadura**, per Annex I of the Junta de Extremadura's official transparency guide for the regional public sector (autonomous bodies, the university, foundations, consortia and public companies), verified on 2026-12-13.
  - **53 from the Principality of Asturias**, per the census in the Court of Audit (Sindicatura de Cuentas) report for financial year 2024 plus the bodies in its 2024 General Account, verified on 2026-12-13.
- Every entity has a **3-letter `codigo_zona`** and lives in its own folder: e.g. the University of Extremadura is in [`data/ext/`](../data/ext) because `ext` are the initials of **Ext**remadura; SESPA is in [`data/ast/`](../data/ast).
- For each entity: name, zone code and name, legal type, scope (Community of Madrid / Extremadura / Principality of Asturias), sector of activity, parent body, address, phone, email, website, **reference person** where the official record names one, status, official source URL and verification date. Fields the official source does not publish stay blank: **phone numbers and officeholders are never invented**.

### The 3 zones (type their 3 initials)

| Code | Zone | Nº | Folder |
|---|---|---:|---|
| `mad` | Community of Madrid | 92 | [`data/mad/`](../data/mad) |
| `ext` | Extremadura | 45 | [`data/ext/`](../data/ext) |
| `ast` | Principality of Asturias | 53 | [`data/ast/`](../data/ast) |

Full catalogue in [`../data/zonas.csv`](../data/zonas.csv) and [`ZONAS.md`](ZONAS.md).

## Versions

| Platform | Technology | How to run |
|---|---|---|
| 🐧 **Linux** (also macOS/Windows) | **Java 17+** (Swing + console, no external dependencies) | `java -jar paginas-amarillas-empresas-publicas-madrid-extremadura-asturias-1.0.0-jar-with-dependencies.jar` |
| 🪟 **Windows** | **.NET 10 / WinForms** (single self-contained `.exe` in the release) | Double-click `PaginasAmarillas-EmpresasPublicasMadExtAst.exe` |
| .NET console (tests/automation) | .NET 10 | `dotnet run --project dotnet/PaginasAmarillas.Cli -- --zona mad` |

Both share the same database: [`../data/empresas_publicas_madrid_extremadura_asturias.csv`](../data/empresas_publicas_madrid_extremadura_asturias.csv) (plus JSON), generated from the per-zone folders.

## Quick use

### Type the zone: `mad`, `ext`, `ast`

Three equivalent ways to open a zone by typing its initials:

1. **In the graphical window**, type just `mad` in “Text to search” —or pick `mad — Comunidad de Madrid` in the “Zone” dropdown— and you will see the 92 Madrid entities with their cards.
2. **In the console**, `--zona mad` (the full name, e.g. `--zona Extremadura` or `--zona Asturias`, and the dropdown label also work):
   ```bash
   java -jar paginas.jar --zona mad --detalle
   java -jar paginas.jar --zona ext
   java -jar paginas.jar --zonas              # list the 3 zones with their counts
   ```
3. **In the interactive console**, type bare `mad`, `zona mad` or `zonas`.

And as always you can search any text (accents and case do not matter) and export to CSV/JSON —the export includes the `codigo_zona` column—:

```bash
java -jar paginas.jar --buscar "canal agua" --detalle
java -jar paginas.jar --persona "Jorge Rodrigo"
java -jar paginas.jar --listar --tipo "Fundación" --zona ast --idioma en
java -jar paginas.jar --datos data/ext --listar     # load a zone folder directly
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --self-test
java -jar paginas.jar --cli                          # interactive: search <text> | mad | zona mad | zonas | list | quit
```
The .NET console uses the same options.

🌍 Interface in **Spanish, English, Basque (euskera) and Asturian (bable)** (`--idioma es|en|eu|ast` or the window's selector).

## Data and how to refresh it

- **Madrid:** the 92 entities from the previous version, from the [Transparency Portal of the Community of Madrid](https://www.comunidad.madrid/transparencia/organizacion-recursos/sector-publico-autonomico), verified on 2026-12-11.
- **Extremadura:** the 45 entities in **Annex I** of the [Junta de Extremadura's guide to active-publicity obligations](https://www.juntaex.es/w/guia-obligaciones-publicidad-activa), plus the Institute of Statistics (IEEX) and the Regional Employment Service (SEXPE), current bodies on juntaex.es absent from that annex. Verified on 2026-12-13; fields the guide does not publish stay blank.
- **Principality of Asturias:** census in the [Sindicatura de Cuentas report, FY2024](https://sindicastur.es/informe/2026-176/) plus the bodies in the [2024 General Account](https://transparencia.asturias.es/economica/presupuestos-cuentas/cuentas-organismos). Albancia, S.L. (wound up in 2025) is excluded; Ditasa is listed as “in liquidation”. Verified on 2026-12-13.
- **Add or fix an entity:** edit it in its zone CSV (`data/<cod>/<cod>.csv`, keeping the folder's `codigo_zona`) and regenerate the consolidated file:
  ```bash
  python3 tools/clasificar_por_zona.py           # validates every folder and regenerates data/empresas_publicas_madrid_extremadura_asturias.csv/.json
  python3 tools/clasificar_por_zona.py --check   # validate only (also in CI)
  ```
- ⚠️ Roles and phone numbers change: **always verify the data at the official source linked in each card** before professional or legal use.

## Building

```bash
cd java && mvn package                                   # Java 17+, runs JUnit 5 tests
cd dotnet && dotnet build PaginasAmarillasEmpresasPublicasMadridExtremaduraAsturias.slnx
dotnet publish PaginasAmarillas.Windows -c Release -r win-x64 --self-contained true -p:PublishSingleFile=true
```

## Project structure

```
├── data/                     # Database BY ZONE — single shared source
│   ├── zonas.csv             # Catalogue: code (3 letters) -> zone -> folder
│   ├── mad/  ext/  ast/      # One folder per zone, with its <cod>.csv and <cod>.json (+ README)
│   └── empresas_publicas_madrid_extremadura_asturias.csv/.json   # Generated consolidated file (do not edit by hand)
├── java/                     # Java/Linux version (Swing + console, Maven)
├── dotnet/
│   ├── PaginasAmarillas.Core/    # Shared logic: model, zone search, CSV, languages, tests
│   ├── PaginasAmarillas.Windows/ # Windows window (WinForms)
│   └── PaginasAmarillas.Cli/     # .NET console (same logic; testable on any OS)
├── tools/                    # clasificar_por_zona.py: validates folders and regenerates the consolidated file
├── scripts/                  # Release ZIP builder and scheduled mirror
└── docs/                     # README and teaching guide in es/en/eu/ast, zone catalogue and GitHub↔GitLab mirror
```

## Tests and mirror

Both versions include `--self-test` (data loading, bare `mad` filtering Madrid, `ext` filtering Extremadura, searches with/without accents, multi-word, by person, zone/type/scope filters, and CSV/JSON export with zone code and languages). The Java version also has JUnit 5 tests (`mvn test`). On GitHub Actions and GitLab CI both versions are rebuilt on every push.

The repository lives on GitHub and is **automatically mirrored to GitLab in both directions** (push to GitHub → GitLab instantly; GitLab → GitHub via a scheduled mirror every 10 minutes in GitHub Actions, plus a CI backup job). Details and token rotation in [`MIRROR.md`](MIRROR.md).

## Licence and data

Code under the **MIT** licence (see [`LICENSE`](../LICENSE)). Data come from official portals (Community of Madrid, Junta de Extremadura, Principality of Asturias and the Sindicatura de Cuentas); always verify the source linked in each card.

---

## Legal notice

- **Unofficial character:** This is a citizen, informational initiative with no connection to the administrations, bodies or companies whose data it collects. It is not an official contact or processing channel.
- **Accuracy:** Data come from public, official sources where stated, but may contain errors or become outdated. Always verify information at the official source before any official or relevant use.
- **Personal data:** Only public contact data are included (officeholders, switchboard/service phones and institutional websites). To request correction or deletion, open an *issue* in this repository. Processing follows Regulation (EU) 2016/679 (GDPR) and Spanish Organic Law 3/2018.
- **Intellectual property:** Code is distributed under the licence in `LICENSE`. Third-party data belong to their respective holders and must be reused under each source's terms.
- **Liability:** The author is not responsible for the use made of this information or for linked third-party content.

<!-- email-linkedin-v1.1.0 -->
## Search by email and LinkedIn (v1.1.0, 2026-12-13)

Every database in this series supports searching by email address and by LinkedIn account. Common dependency-free tool:

```bash
python3 buscar_contactos.py --email text
python3 buscar_contactos.py --linkedin company
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

The `email_verificacion` column shows each email's status (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) and the `linkedin` column holds the verified corporate page when one exists. Per-repository detail: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
