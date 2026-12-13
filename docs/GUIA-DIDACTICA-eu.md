# Didaktika-gida — Madril, Extremadura eta Asturiaseko Enpresa Publikoen Orrialde Horiak

*Programa pausoz pauso erabiltzen ikasteko, enpresa publikoa zer den ulertzeko eta adibide errealeekin praktikatzeko. [Español](GUIA-DIDACTICA-es.md) · [English](GUIA-DIDACTICA-en.md) · [Asturianu (bable)](GUIA-DIDACTICA-ast.md) ere bai.*

---

## 1. Zer da enpresa publiko bat?

**Enpresa publikoa** interes orokorreko zerbitzu bat (garraioa, ura, etxebizitza…) eskaintzen duen erakundea da, eta haren kapitala edo tutoretza administrazio publiko batena da. Bertsio honetan hiru administrazio-eremu daude:

- **Madrilgo Erkidegoa** (metroa, Canal de Isabel II, ospitaleak, unibertsitate publikoak…) eta **Madrilgo Udala** (EMT autobusak, EMVS etxebizitza, Mercamadrid, IFEMA…),
- **Extremadurako Junta** (Extremadurako Osasun Zerbitzua, Extremadurako Unibertsitatea, GPEX, CEXMA…) eta
- **Asturiaseko Printzerria** (SESPA, SERIDA, Oviedoko Unibertsitatea, RTPA…).

Forma juridiko desberdinak dituzte, eta programa honek bereizten ditu:

| Mota | Adibidea | Gako-ideia |
|---|---|---|
| Merkataritza-sozietate publikoa | Metro de Madrid, S.A.; Canal de Isabel II, S.A. | Edozein enpresa bezala, baina jabari publikokoa |
| Erakunde publikoa / Agentzia | Servicio Madrileño de Salud; Agencia de Ciberseguridad | Sail baten zerbitzura dagoen nortasun juridiko propioa duen organoa |
| Partzuergoa | Consorcio Urbanístico Ciudad Universitaria | Administrazio batzuek proiektu batean elkarlanean (adib. hirigintza) |
| Fundazio publikoa | Fundación IMDEA Energía; Fundación Canal | Interes orokorreko helburura bideratutako ondarea |
| Unibertsitate publikoa | Universidad Complutense; Universidad Politécnica | Irakaskuntza eta ikerkuntza finantziazio publikoarekin |

## 2. Zer datu gordetzen ditu programak?

**190 entitateetako** bakoitzeko (Madril: Gardentasun Atariko fitxa ofiziala, 2026-12-11n egiaztatuta; Extremadura: Junta de Extremaduraren gardentasun-gidako I. eranskina, eta Asturias: Kontuen Sindicaturaren 2024ko txostena eta 2024ko Kontu Orokorra, 2026-12-13an egiaztatuta):

- **Izena**, **zona-kodea** (3 letra: `mad`, `ext`, `ast`) eta, badagoenean, **sigla** (EMT, CRTM…).
- **Mota**, **eremua** (Madrilgo Erkidegoa / Extremadura / Asturiaseko Printzerria) eta **jarduera-sektorea**.
- **Atxikipeneko saila**.
- **Kontaktua**: helbidea, telefonoa, posta elektronikoa eta webgunea —fitxa ofizialean argitaratzen badira—.
- **Erreferentziazko pertsona**: fitxa ofizialean izendatutako titularra/arduraduna, presidentea edo kontseilari delegatua. Ez badago jasota, «Consultar organigrama oficial» ikusiko duzu eta iturriaren esteka.
- **Egoera** (aktiboa edo likidazioan), **iturri ofiziala** (URLa) eta **egiaztapen-data**.

> 💡 Pentsa entitate bakoitza kutxa batean gordetako **bisita-txartela** dela. Bilatzea txartel zuzena aurkitzea da.

## Zona-k: idatzi haien hasierakoak

Datuak **zonaka bereizitako karpetetan** daude, eta zona bakoitza haren **3 hizkiko kodea** idatziz irekitzen da: **Mad**rilentzat idatzi **`mad`** (asmatu duzun bezala 😉), **Ext**remadurarentzat `ext`, Asturiaseko Printzerriarentzat `ast`.

| Kodea | Zona | Kop. | Datuak |
|---|---|---|
| `mad` | Madrilgo Erkidegoa | 92 | `data/mad/mad.csv` |
| `ext` | Extremadura | 45 | `data/ext/ext.csv` |
| `ast` | Asturiaseko Printzerria | 53 | `data/ast/ast.csv` |

Katalogo osoa `data/zonas.csv` fitxategian eta [`ZONAS.md`](ZONAS.md) dokumentuan. Zona bat irekitzeko hiru modu baliokide: (1) idatzi `mad` bakarrik leihoaren bilaketa-eremuan —edo aukeratu `mad — Comunidad de Madrid` «Zona» goitibeherakoan—; (2) `--zona mad` kontsolan (izen osoak ere balio du); (3) `mad` bakarrik, `zona mad` edo `zonas` kontsola interaktiboan.

> 💡 Kodea **bakarrik** idazteak (`mad`, `ext`, `ast`) zona horretatik iragazten du. `mad ura` jada ez da «kodea bakarrik»: eremu guztietan bilatzen du.

## 3. Lehen abiaraztea

### Linuxen (Java)
Java 17 edo berriagoa behar duzu (`java -version` komandoarekin egiazta dezakezu). ZIPa deskonprimitu duzun karpetatik:
```bash
java -jar paginas-amarillas-empresas-publicas-madrid-extremadura-asturias-1.0.0-jar-with-dependencies.jar
```
Leiho bat irekiko da. Argumenturik gabe, programak beti irekitzen du leiho grafikoa.

### Windowsen (.NET)
64 biteko Windows 10/11 behar duzu; ez duzu ezer gehiago instalatu beharrik: egin klik bikoitza `PaginasAmarillas-EmpresasPublicasMadExtAst.exe` fitxategian (bertsioaren «dena batera» bertsio autonomoa).

## 4. Bilaketa pausoz pauso (leiho grafikoa)

1. **Idatzi hitz bat** «Bilatu beharreko testua» eremuan: `metro`, `agua`, `vivien`, `IMDEA`…
   - Azentuak eta maiuskulek ez dute axola: `television` aurkitzen du «Radio Televisión Madrid».
   - Hitz batzuk idazten badituzu (`canal agua`), **guztiak** agertu behar dira (edozein eremutan).
2. **Iragazi** «Zona», «Mota» eta «Eremua» goitibeherakoekin (adib. Zona = *ast — Principado de Asturias*, Mota = *Fundación*).
3. **Egin klik enpresa batean** zerrendan: behean ikusiko duzu haren fitxa osoa —telefonoa, posta elektronikoa, erreferentziazko pertsona, iturri ofiziala, egiaztapen-data—.
4. **Esportatu…** ikusgai dagoen zerrenda CSV edo JSON fitxategi batean gordetzen du kalkulu-orri batean erabiltzeko.

Gidatutako adibideak: 🔎 `mad` → Madrilgo 92 entitateak (Metro de Madrid, Canal de Isabel II, ospitaleak, unibertsitateak…). 🔎 `ext` → Extremadurako 45 entitateak: Osasun Zerbitzua (SES), Extremadurako Unibertsitatea, GPEX, CEXMA… 🔎 `ast` → Asturiaseko 53 entitateak: SESPA, SERIDA, Oviedoko Unibertsitatea, RTPA… 🔎 `metro` → Metro de Madrid, S.A. (91 379 88 00). 🔎 `canal agua` → Canal de Isabel II (erakunde publikoa eta sozietatea), Canal Extensia, Canal Gestión Lanzarote, Fundación Canal. 🔎 Mota = *Universidad pública* → zortzi unibertsitate publikoak (sei Madrilgoak, Extremadurakoa eta Oviedokoa).

## 5. Kontsolatik bilatzea

```bash
java -jar paginas.jar --buscar "canal agua" --detalle   # hitz guztiek bat etorri behar dute, fitxa osoak
java -jar paginas.jar --persona "Jorge Rodrigo"         # erreferentziazko pertsonetan soilik
java -jar paginas.jar --listar --tipo "Fundación"       # motaren arabera iragazita zerrendatzen du
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --cli                             # kontsola interaktiboa: bilatu/zerrendatu/laguntza/irten
java -jar paginas.jar --ayuda                           # aukera guztiak
```
.NET kontsolak (`PaginasAmarillas.Cli`) aukera berberak onartzen ditu eta Windows leihoaren logika partekatzen du; probetarako eta automatizaziorako erabilgarria da.

## 6. Hizkuntza aldatzea

Interfazea **lau hizkuntzatan** dago. Leihoan, erabili «Hizkuntza» hautatzailea; kontsolan: `--idioma es|en|eu|ast` (gaztelania, ingelesa, euskara, asturiera/bable).

## 7. Enpresaren fitxa irakurtzea

Adibidea (Canal de Isabel II, S.A.): Zona-kodea = `mad` · Mota = merkataritza-sozietate publikoa · Eremua = Madrilgo Erkidegoa · Jarduera = edateko ura eta saneamendua · Telefonoa 91 545 12 34 · Posta elektronikoa contacto@canaldeisabelsegunda.es · Erreferentziazko pertsona fitxa ofizialean izendatutakoa · **Iturri ofiziala**: Gardentasun Atariko fitxaren lotura — **egiaztatu beti iturri hori** datua oraindik indarrean dagoela baieztatzeko.

## 8. Pribatutasuna eta erabilera ona

- Aipatutako pertsonak **arduradun publikoak** dira (goi-kargudunak edo titularrak) fitxa ofizial publikoen arabera: ez dago telefono edo posta pertsonalik.
- Datuak **argazki bat** dira (Madril: 2026-12-11; Extremadura eta Asturias: 2026-12-13). Karguak eta telefonoak aldatu egiten dira: egiaztatu lotutako iturburuan daturen bat izapide ofizialetarako, kontrataziorako edo bidalketarako erabili aurretik.
- Programa **konexiorik gabe** funtzionatzen du: bilaketa, iragazketa eta esportazioa zure ordenagailuan egiten dira. Datuen eguneratzeak soilik (`tools/clasificar_por_zona.py`) erabiltzen du internet.

## 9. Jakin-minduentzat: eraikitzea eta autoegiaztapenak

```bash
java -jar paginas.jar --self-test     # egiaztapen automatikoak (Java bertsioa)
PaginasAmarillas.Cli --self-test      # kontrol berberak (.NET)
cd java && mvn test                   # Java bertsioko JUnit 5 probak
```
Zerbait huts egiten badu, irteera-kodea ez-zero izango da eta mezuak azalduko du zer gertatu den (adib. datu-fitxategia falta bada, `--datos <bidea>` edo `PAGINAS_AMARILLAS_DATOS` aldagaia iradokiko du).

## 10. Datuak eguneratzea

```bash
python3 tools/clasificar_por_zona.py
```
Scriptak zonako karpetak (`data/mad/`, `data/ext/`, `data/ast/`) balioztatzen ditu eta bateratutako `data/empresas_publicas_madrid_extremadura_asturias.csv` eta `.json` birsortzen ditu. Bi aplikazioek (Java eta .NET) **fitxategi bera** irakurtzen dute, beraz eguneratze bakarrak biei balio die.


Zona bakoitza bere karpetan bizi da (`data/<cod>/<cod>.csv`). Entitate bat **gehitzeko edo zuzentzeko**, editatu haren zonako CSVan (karpetaren `codigo_zona` errespetatuta) eta birsortu bateratua:

```bash
python3 tools/clasificar_por_zona.py           # karpeta guztiak balioztatzen ditu eta data/empresas_publicas_madrid_extremadura_asturias.csv/.json birsortzen du
python3 tools/clasificar_por_zona.py --check   # soilik balioztatzea (CIak ere egiten du)
```

Bi aplikazioek (Java eta .NET) **bateratu bera** irakurtzen dute, beraz eguneratze bakarrak biei balio die. Bateratua ezabatzen baduzu, bi programak zuzenean zonaka karpetak irakurtzera itzultzen dira (`data/mad/mad.csv`, …).

## 11. Proposatutako ariketak

1. Idatzi `mad` bakarrik bilaketa-eremuan. Zenbat entitate daude? Eta `ext` edo `ast` idaztean?
2. Aurkitu Metro de Madriden eta SESPAk (zona `ast`) telefonoak. Zein eremutakoak dira?
2. Bilatu `IMDEA` eta adierazi agertzen diren institutuak. Zer mota entitate dira?
3. Bilatu pertsonaren arabera: zein enpresek dute Jorge Rodrigo Domínguez titular/presidente gisa fitxan?
4. Esportatu fundazio guztiak CSVra (`--listar --tipo Fundación --exportar fundaciones.csv`) eta ireki kalkulu-orri batean.
5. Aldatu interfazea euskaraz edo asturieraz eta errepikatu `metro` bilaketa. Emaitza berdinak ematen ditu? (Bai: datuak ez dira aldatzen, interfazea soilik.)
6. Eraiki Java bertsioa iturritik (`cd java && mvn package`) eta exekutatu `--self-test` zure JARrarekin.

## 12. Non dagoen zer

| Karpeta | Edukia |
|---|---|
| `data/` | Partekatutako datu-basea (CSV + JSON) |
| `java/` | Linux programa (Java/Swing + kontsola) |
| `dotnet/PaginasAmarillas.Windows/` | Windows programa (.NET/WinForms) |
| `dotnet/PaginasAmarillas.Core/` | Logika partekatua (bilatzailea, hizkuntzak, probak) |
| `dotnet/PaginasAmarillas.Cli/` | .NET kontsola (probetarako erabilgarria) |
| `tools/` | Datu ofizialen erauzgailua |
| `docs/` | Gida hau eta lau READMEak |

Bilatu zoriontsu! 🟡
