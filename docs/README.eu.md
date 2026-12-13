# Madril, Extremadura eta Asturiaseko Enpresa Publikoen Orrialde Horiak

> Madrilgo, Extremadurako eta Asturiaseko Printzerriko enpresa publikoen **harremanetarako datuak** (telefonoa, posta elektronikoa, helbidea, webgunea) eta **erreferentziazko pertsonak** (titularra, presidentea, kontseilari delegatua) bilatzeko tresna, **zonaka bereizitako karpetetan** antolatuta.
>
> ✏️ **Idatzi zonaren hasierakoak:** **Mad**rilentzat idatzi **`mad`** (asmatu duzun bezala 😉), **Ext**remadurarentzat `ext`, Asturiaseko Printzerriarentzat `ast`. Hiru hizkiko kodeak zuzenean irekitzen du zona horretako karpeta: `data/mad/`, `data/ext/`, `data/ast/`, …
>
> 🌐 GitHub: [BENDER35/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias) · 🦊 GitLab (ispilua): [BENDER_5000/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias](https://gitlab.com/BENDER_5000/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias) · 📦 ZIP releasea: [v1.0.0](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias/releases/tag/v1.0.0)
>
> 🌍 [Español](../README.md) · [English](README.en.md) · [Asturianu (bable)](README.ast.md) — 🪜 Irakaskuntza-gida: [Euskara](GUIA-DIDACTICA-eu.md)

## Zer da?

Madrilgo enpresa publikoen «Orrialde Hori»en eta sektoreka bertsioaren ideia bera, baina **oraingoan hiru autonomia-erkidegotako enpresa publikoekin** eta **zonaka bereizitako karpetetan**:

- Guztira **190 entitate**: aurreko bertsioko **92 Madrilgo entitate**, **45 Extremadurako** (Junta de Extremaduraren gardentasun-gidako I. eranskina) eta **53 Asturiaseko Printzerriko** (Kontuen Sindicaturaren 2024ko zentsua eta 2024ko Kontu Orokorra).
- Entitate bakoitzak **3 hizkiko `codigo_zona`** bat du eta bere karpetan bizi da: adibidez, Extremadurako Unibertsitatea [`data/ext/`](../data/ext) karpetan dago, `ext` **Ext**remaduraren inizialak direlako; SESPA [`data/ast/`](../data/ast) karpetan dago.
- Entitate bakoitzarentzat: izena, sektore-kodea eta izena, forma juridikoa, eremua (Estatukoa / Madrilgo Erkidegokoa / Madrilgo Udalaren), jarduera-sektorea, atxikipen-erakundea, helbidea, telefonoa, posta elektronikoa, webgunea, **erreferentziazko pertsona** fitxa ofizialak izendatzen duenean, egoera, iturri ofizialaren URLa eta egiaztapen-data. Daturen bat fitxa ofizialean agertzen ez bada, programak adierazten du eta iturrirantz estekatzen du.

### 3 zona-k (idatzi haien 3 inizialak)

| Kodea | Zona | Kop. | Karpeta |
|---|---|---:|---|
| `mad` | Madrilgo Erkidegoa | 92 | `data/mad/mad.csv` |
| `ext` | Extremadura | 45 | `data/ext/ext.csv` |
| `ast` | Asturiaseko Printzerria | 53 | `data/ast/ast.csv` |

Katalogo osoa [`../data/zonas.csv`](../data/zonas.csv) fitxategian eta [`ZONAS.md`](ZONAS.md) dokumentuan.

## Bertsioak

| Plataforma | Teknologia | Nola exekutatu |
|---|---|---|
| 🐧 **Linux** (macOS/Windows ere) | **Java 17+** (Swing + kontsola, kanpoko mendekotasunik gabe) | `java -jar paginas-amarillas-empresas-publicas-madrid-extremadura-asturias-1.0.0-jar-with-dependencies.jar` |
| 🪟 **Windows** | **.NET 10 / WinForms** (releaseko `.exe` bakarra, beregain) | Saguaren bikoiztu klik `PaginasAmarillas-EmpresasPublicasMadExtAst.exe` fitxategian |
| .NET kontsola (probak eta automatizazioa) | .NET 10 | `dotnet run --project dotnet/PaginasAmarillas.Cli -- --zona mad` |

Bi interfazeak **funtzioetan berdinak** dira eta datu-base bera partekatzen dute: [`../data/empresas_publicas_madrid_extremadura_asturias.csv`](../data/empresas_publicas_madrid_extremadura_asturias.csv) (eta JSON bertsioa), sektoreka karpetetatik sortua.

## Erabilera azkarra

### Idatzi zona: `mad`, `ext`, `ast`…

Zona bat haren inizialak idatziz irekitzeko hiru modu baliokide daude:

1. **Leiho grafikoan**, idatzi `mad` bakarrik «Bilatu beharreko testua» eremuan —edo aukeratu `mad — Comunidad de Madrid` «Zona» goitibeherakoan— eta Madrilgo 92 entitateak ikusiko dituzu haien fitxekin.
2. **Kontsolan**, `--zona mad` (izen osoak edo `mad — Comunidad de Madrid` etiketak ere balio dute):
   ```bash
   java -jar paginas.jar --zona mad --detalle
   java -jar paginas.jar --zona ext
   java -jar paginas.jar --zonas             # 3 zona-k eta bakoitzak zenbat entitate duen zerrendatzen du
   ```
3. **Kontsola interaktiboan**, idatzi `mad` bakarrik, `zona mad` edo `zonas`.

Eta, beti bezala, edozein testu bilatu dezakezu (azentuak eta maiuskulak ez dira axola) eta CSV/JSONra esportatu —esportazioak `codigo_zona` zutabea dakar—:

```bash
java -jar paginas.jar --buscar "canal agua" --detalle
java -jar paginas.jar --persona "Jorge Rodrigo"
java -jar paginas.jar --listar --tipo "Fundación" --zona ast --idioma eu
java -jar paginas.jar --datos data/ext --listar     # zuzenean zona-karpeta bat kargatzen du
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --self-test
java -jar paginas.jar --cli                          # kontsola interaktiboa: bilatu <testua> | mad | zona mad | zonak | zerrendatu | irten
```
.NET kontsolak aukera berdinak erabiltzen ditu.

🌍 Interfazea **gaztelaniaz, ingelesez, euskaraz eta asturieraz** dago (`--idioma es|en|eu|ast` edo leihoaren hautatzailea).

## Datuak eta nola eguneratu

- **Madril-eremua:** aurreko bertsioko 92 entitateak, [Madrilgo Erkidegoko Gardentasun Ataritik](https://www.comunidad.madrid/transparencia/organizacion-recursos/sector-publico-autonomico) aterata eta 2026-12-11n egiaztatuta.
- **Extremadura-eremua:** [Junta de Extremaduraren gardentasun-gidako](https://www.juntaex.es/w/guia-obligaciones-publicidad-activa) I. eranskinaren 45 entitateak, gehi IEEX eta SEXPE (juntaex.es-en indarrean daudenak, nahiz eta eranskinean ez dauden); 2026-12-13an egiaztatuta.
- **Asturias-eremua:** [Kontuen Sindicaturaren 2024ko txostenaren](https://sindicastur.es/informe/2026-176/) zentsua gehi [2024ko Kontu Orokorreko](https://transparencia.asturias.es/economica/presupuestos-cuentas/cuentas-organismos) organismoak; Albancia, S.L. (2025ean iraungita) kanpo, Ditasa «likidazioan» gisa; 2026-12-13an egiaztatuta.
- **Entitate bat gehitzeko edo zuzentzeko:** editatu haren zonako CSVan (`data/<cod>/<cod>.csv`, karpetaren `codigo_zona` errespetatuta) eta birsortu bateratua:
  ```bash
  python3 tools/clasificar_por_zona.py           # karpeta guztiak balioztatzen ditu eta data/empresas_publicas_madrid_extremadura_asturias.csv/.json birsortzen du
  python3 tools/clasificar_por_zona.py --check   # soilik balioztatzea (CIan ere)
  ```
- ⚠️ Karguak eta telefonoak aldatzen dira: **egiaztatu beti datua fitxa bakoitzean estekatutako iturri ofizialean** erabilera profesional edo juridikoa egin aurretik.

## Kodea konpilatzea

```bash
cd java && mvn package                                   # Java 17+, JUnit 5 probak exekutatzen ditu
cd dotnet && dotnet build PaginasAmarillasEmpresasPublicasMadridExtremaduraAsturias.slnx
dotnet publish PaginasAmarillas.Windows -c Release -r win-x64 --self-contained true -p:PublishSingleFile=true
```

## Proiektuaren egitura

```
├── data/                     # Datu-basea ZONAKA — jatorri bakarra, partekatua
│   ├── zonas.csv             # Katalogoa: kodea (3 letra) -> zona -> karpeta
│   ├── mad/  ext/  ast/      # Zona bakoitzeko karpeta bat, bere <cod>.csv eta <cod>.json fitxategiekin (+ README)
│   └── empresas_publicas_madrid_extremadura_asturias.csv/.json   # Bateratu sortua (ez editatu eskuz)
├── java/                     # Java/Linux bertsioa (Swing + kontsola, Maven)
├── dotnet/
│   ├── PaginasAmarillas.Core/    # Logika partekatua: eredua, zonaka bilaketa, CSV, hizkuntzak, probak
│   ├── PaginasAmarillas.Windows/ # Windows leihoa (WinForms)
│   └── PaginasAmarillas.Cli/     # .NET kontsola (logika bera; edozein sistematan probagarria)
├── tools/                    # clasificar_por_zona.py: karpetak balioztatzen ditu eta bateratua birsortzen du
├── scripts/                  # Release ZIParen eraikitzailea
└── docs/                     # README eta irakaskuntza-gida es/en/eu/ast hizkuntzetan, sektore-katalogoa eta GitHub↔GitLab ispiluza
```

## Probak eta ispilua

Bi bertsioek `--self-test` dute (datuen karga, `mad` bakarrik idazteak Madrilgo zona iragazten duela, `ext` idazteak Extremadurakoa, azentuekin/azenturik gabeko bilaketak, hainbat hitz, pertsonaren arabera, zona/mota/eremua iragazkiak, eta CSV/JSON esportazioa zona-kodearekin eta hizkuntzak). Java bertsioak JUnit 5 probak ere baditu (`mvn test`). GitHub Actionsen eta GitLab CIan bi bertsioak berreraikitzen dira push bakoitzean.

Biltegia GitHuben bizi da eta **GitLaben automatikoki ispilatzen da bi noranzkoetan** (GitHubera bultzatzeak berehala ispilatzen du GitLabera; GitLab→GitHub GitHub Actionseko 10 minutuko ispilu programatuarekin egiten da, 2026-12-13an bi noranzkoetan egiaztatuta, gehi CIko babes-joboa). Xehetasunak eta tokenen txandakatzea [`MIRROR.md`](MIRROR.md) dokumentuan.

## Lizentzia eta datuak

Kodea **MIT** lizentziapean (ikus [`../LICENSE`](../LICENSE)). Datuak atari ofizialetatik datoz (Madrilgo Erkidegoko Gardentasun Ataria, Junta de Extremadura, Asturiaseko Printzerria eta Kontuen Sindicatura); erabili karta bakoitzean estekatutako iturria egiaztatuta. Lege-oharra [`../README.md`](../README.md#aviso-legal) gaztelaniazko READMEan.

<!-- email-linkedin-v1.1.0 -->
## Posta elektronikoaren eta LinkedInen bidezko bilaketa (v1.1.0, 2026-12-13)

Serie honetako datu-base guztiek posta elektronikoaren eta LinkedIn kontuaren bidezko bilaketa onartzen dute. Mendekotasunik gabeko tresna komun:

```bash
python3 buscar_contactos.py --email testua
python3 buscar_contactos.py --linkedin enpresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

`email_verificacion` zutabeak posta bakoitzaren egoera erakusten du (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) eta `linkedin` zutabeak egiaztatutako enpresa orria dauka existitzen bada. Xehetasunak: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
