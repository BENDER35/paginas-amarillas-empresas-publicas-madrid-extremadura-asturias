# Páxines Amarilles de les Empreses Públiques de Madrid, Estremadura y Asturies

> Buscador de datos de contautu (teléfonu, corréu, direición, web) y persones de referencia (titular, presidente/a, conseyera/o delegáu/a) d'empreses públiques **de Madrid, Estremadura y el Principáu d'Asturies**, organizaes en **carpetes separaes por zona**.
>
> ✏️ **Teclea les iniciales de la zona:** pa **Mad**rid teclea **`mad`** (como habrás adivináu 😉), pa **Est**remadura `ext`, pal Principáu d'**Ast**uries `ast`. El códigu de 3 lletres abre direutamente la carpeta d'esa zona: `data/mad/`, `data/ext/`, `data/ast/`, …
>
> 🌐 GitHub: [BENDER35/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias) · 🦊 GitLab (espeyu): [BENDER_5000/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias](https://gitlab.com/BENDER_5000/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias) · 📦 Release en ZIP: [v1.0.0](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias/releases/tag/v1.0.0)
>
> 🌍 [Español](../README.md) · [English](README.en.md) · [Euskara](README.eu.md) — 🪜 Guía didáutica: [Asturianu](GUIA-DIDACTICA-ast.md)

## Qué ye

La mesma idea que les «Páxines Amarilles de les Empreses Públiques de Madrid» y la edición por sectores, pero **esta vez con empreses públiques de tres comunidaes autónomes** y **en carpetes separaes por zona**:

- **190 entidaes** en total: les **92 de Madrid** de la versión anterior, les **45 d'Estremadura** (Anexu I de la guía oficial de tresparencia de la Xunta d'Estremadura) y les **53 del Principáu d'Asturies** (censu del informe de la Sindicatura de Cuentes 2024 y Cuenta Xeneral 2024).
- Cada entidá tien el so `codigo_zona` de **3 lletres** y vive na so carpeta: p. ex. la Universidá d'Estremadura ta en [`data/ext/`](../data/ext) porque `ext` son les iniciales d'**Est**remadura; el SESPA ta en [`data/ast/`](../data/ast).
- Por entidá: nome, códigu y nome de sector, tipu jurídicu, ámbitu (Estatal / Comunidá de Madrid / Conceyu de Madrid), sector d'actividá, organismu d'adscripción, direición, teléfonu, corréu, web, **persona de referencia** cuando la ficha oficial la noma, estáu, URL de la fonte oficial y fecha de verificación. Cuando un datu nun consta na ficha, el programa indícalu y enlaza a la fonte.

### Les 3 zones (teclea les sos 3 iniciales)

| Códigu | Zona | Nº | Carpeta |
|---|---|---:|---|
| `mad` | Comunidá de Madrid | 92 | `data/mad/mad.csv` |
| `ext` | Estremadura | 45 | `data/ext/ext.csv` |
| `ast` | Principáu d'Asturies | 53 | `data/ast/ast.csv` |

Catálogu completu en [`../data/zonas.csv`](../data/zonas.csv) y en [`ZONAS.md`](ZONAS.md).

## Versiones

| Plataforma | Teunoloxía | Cómo s'executa |
|---|---|---|
| 🐧 **Linux** (tamién macOS/Windows) | **Java 17+** (Swing + consola, sin dependencies esternes) | `java -jar paginas-amarillas-empresas-publicas-madrid-extremadura-asturias-1.0.0-jar-with-dependencies.jar` |
| 🪟 **Windows** | **.NET 10 / WinForms** (`.exe` únicu autónomu na release) | Doble clic en `PaginasAmarillas-EmpresasPublicasMadExtAst.exe` |
| Consola .NET (pruebes y automatización) | .NET 10 | `dotnet run --project dotnet/PaginasAmarillas.Cli -- --zona mad` |

Ambes interfaces son **idéntiques en funciones** y comparten la mesma base de datos: [`../data/empresas_publicas_madrid_extremadura_asturias.csv`](../data/empresas_publicas_madrid_extremadura_asturias.csv) (y la so versión JSON), xenerada dende les carpetes por zona.

## Usu rápidu

### Teclea la zona: `mad`, `ext`, `ast`…

Hai tres formes equivalentes d'abrir una zona tecleando les sos iniciales:

1. **Na ventana gráfica**, escribe solo `mad` en «Testu a buscar» —o escoyi `mad — Comunidad de Madrid` nel desplegable «Zona»— y vas ver les 92 entidaes madrileñes cola so ficha.
2. **Na consola**, `--zona mad` (tamién val el nome completu o la etiqueta `mad — Comunidad de Madrid`):
   ```bash
   java -jar paginas.jar --zona mad --detalle
   java -jar paginas.jar --zona ext
   java -jar paginas.jar --zonas             # llista les 3 zones col so nº d'entidaes
   ```
3. **Na consola interactiva**, escribe `mad` a secas, `zona mad` o `zonas`.

Y, como siempre, puedes buscar por cualquier testu (ensin importar acentos nin mayúscules) y esportar a CSV/JSON —la esportación incluye la columna `codigo_zona`—:

```bash
java -jar paginas.jar --buscar "canal agua" --detalle
java -jar paginas.jar --persona "Jorge Rodrigo"
java -jar paginas.jar --listar --tipo "Fundación" --zona ast --idioma ast
java -jar paginas.jar --datos data/ext --listar     # cargar direutamente una carpeta de zona
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --self-test
java -jar paginas.jar --cli                          # consola interactiva: buscar <testu> | mad | zona mad | zones | llistar | salir
```
Na consola .NET los comandos son los mesmos.

🌍 La interfaz ta en **español, inglés, euskera y asturianu (bable)** (`--idioma es|en|eu|ast` o'l selector de la ventana).

## Datos y cómo actualizalos

- **Ámbitu Madrid:** les 92 entidaes de la versión anterior, estrayíes del [Portal de Tresparencia de la Comunidá de Madrid](https://www.comunidad.madrid/transparencia/organizacion-recursos/sector-publico-autonomico) y verificaes el 2026-12-11.
- **Ámbitu Estremadura:** les 45 entidaes del Anexu I de la [guía oficial de tresparencia de la Xunta d'Estremadura](https://www.juntaex.es/w/guia-obligaciones-publicidad-activa), más el IEEX y el SEXPE; verificaes el 2026-12-13.
- **Ámbitu Asturies:** censu del [informe de la Sindicatura de Cuentes 2024](https://sindicastur.es/informe/2026-176/) más los organismos de la [Cuenta Xeneral 2024](https://transparencia.asturias.es/economica/presupuestos-cuentas/cuentas-organismos); verificaes el 2026-12-13.
- **Añadir o correxir una entidá:** edítala nel CSV de la so zona (`data/<cod>/<cod>.csv`, respetando'l `codigo_zona` de la carpeta) y rexenera'l consolidáu:
  ```bash
  python3 tools/clasificar_por_zona.py           # valida toles carpetes y rexenera data/empresas_publicas_madrid_extremadura_asturias.csv/.json
  python3 tools/clasificar_por_zona.py --check   # solo validar (tamién en CI)
  ```
- ⚠️ Los cargos y teléfonos camuden: **verifica siempre'l datu na web/fonte oficial enlazada** enantes d'un usu profesional o xurídicu.

## Compilar dende'l códigu

```bash
cd java && mvn package                                   # Java 17+, executa los tests JUnit 5
cd dotnet && dotnet build PaginasAmarillasEmpresasPublicasMadridExtremaduraAsturias.slnx
dotnet publish PaginasAmarillas.Windows -c Release -r win-x64 --self-contained true -p:PublishSingleFile=true
```

## Estructura del proyeutu

```
├── data/                     # Base de datos POR ZONES — única fonte, compartida
│   ├── zonas.csv             # Catálogu: códigu (3 lletres) -> zona -> carpeta
│   ├── mad/  ext/  ast/      # Una carpeta por zona, col so <cod>.csv y <cod>.json (+ README)
│   └── empresas_publicas_madrid_extremadura_asturias.csv/.json   # Consolidáu xeneráu (nun editar a mano)
├── java/                     # Versión Java/Linux (Swing + consola, Maven)
├── dotnet/
│   ├── PaginasAmarillas.Core/    # Lóxica común: modelu, buscador por zona, CSV, idiomes, pruebes
│   ├── PaginasAmarillas.Windows/ # Ventana pa Windows (WinForms)
│   └── PaginasAmarillas.Cli/     # Consola .NET (mesma lóxica; permite probar en cualquier SO)
├── tools/                    # clasificar_por_zona.py: valida carpetes y rexenera'l consolidáu
├── scripts/                  # Compilación de la release en ZIP
└── docs/                     # README y guía didáutica en es/en/eu/ast, catálogu de zones y espeyu GitHub↔GitLab
```

## Pruebes y espeyu

Ambes versiones inclúin `--self-test` (carga de datos, que `mad` a secas filtra la zona de Madrid, busques con/sin acentos, multi-palabra, por persona, filtros por zona/tipu/ámbitu y esportación CSV/JSON con códigu de zona ya idiomes). La versión Java además tien tests JUnit 5 (`mvn test`). En GitHub Actions y GitLab CI recompílense dambes versiones en cada push.

El repositoriu vive en GitHub y **espeya automáticamente en GitLab en dambes direeciones** (un push a GitHub espeya al instante en GitLab; GitLab→GitHub faise con un espeyu programáu cada 10 minutos en GitHub Actions, verificáu en dambes direeciones el 2026-12-13, más el job de CI de respaldu). Detalles y rotación de tokens en [`MIRROR.md`](MIRROR.md).

## Llicencia y datos

Códigu sol llicencia **MIT** (ver [`../LICENSE`](../LICENSE)). Los datos proceden de portales oficiales (Portal de Tresparencia de la Comunidá de Madrid, Xunta d'Estremadura, Principáu d'Asturies y Sindicatura de Cuentes); úsalos verificando la fonte enlazada en cada ficha. Mira l'avisu llegal nel [README n'español](../README.md#aviso-legal).
