# Guía didáutica — Páxines Amarilles de les Empreses Públiques de Madrid, Estremadura y Asturies

*P'aprender a usar el programa pasu a pasu, entender qué ye una empresa pública y practicar con exemplos reales. Tamién en [Español](GUIA-DIDACTICA-es.md) · [English](GUIA-DIDACTICA-en.md) · [Euskara](GUIA-DIDACTICA-eu.md).*

---

## 1. ¿Qué ye una empresa pública?

Una **empresa pública** ye una entidá que presta un serviciu d'interés xeneral (tresporte, agua, vivienda…) y que'l so capital o tutela depende d'una alministración pública. Nesti programa hai trés ámbitos autonómicos:

- la **Comunidá de Madrid** (Metro, Canal de Isabel II, hospitales, universidaes públiques…) y el **Conceyu de Madrid** (EMT d'autobuses, EMVS de vivienda, Mercamadrid, IFEMA…),
- la **Xunta d'Estremadura** (Serviciu Estrameñu de Salú, Universidá d'Estremadura, GPEX, CEXMA…) y
- el **Principáu d'Asturies** (SESPA, SERIDA, Universidá d'Uviéu, RTPA…).

Nun toes tienen la mesma forma xurídica. Nesti programa distinguimos:

| Tipu | Exemplu | Idea clave |
|---|---|---|
| Sociedá mercantil pública | Metro de Madrid, S.A.; Canal de Isabel II, S.A. | Empresa como cualesquier otra, pero de titularidá pública |
| Ente públicu / Axencia | Servicio Madrileño de Salud; Agencia de Ciberseguridad | Organismu con personalidá propia al serviciu d'una conseyera |
| Consorciu | Consorcio Urbanístico Ciudad Universitaria | Varies alministraciones collaboren nun proyeutu (p. ex. urbanísticu) |
| Fundación pública | Fundación IMDEA Energía; Fundación Canal | Patrimoniu destináu a un fin d'interés xeneral |
| Universidá pública | Universidad Complutense; Universidad Politécnica | Docencia ya investigación con financiación pública |

## 2. ¿Qué datos guarda'l programa?

Por caúna de les **190 entidaes** (Madrid: ficha oficial nel Portal de Tresparencia, verificaes el 2026-12-11; Estremadura: guía oficial de tresparencia de la Xunta d'Estremadura, Anexu I, y Asturies: informe de la Sindicatura de Cuentes 2024 y Cuenta Xeneral 2024, verificaes el 2026-12-13):

- **Nome**, **códigu de zona** (3 lletres: `mad`, `ext`, `ast`) y **sigla** cuando la hai (EMT, CRTM…).
- **Tipu**, **ámbitu** (Comunidá de Madrid / Estremadura / Principáu d'Asturies) y **sector d'actividá**.
- **Conseyera d'adscripción**.
- **Contautu**: direición, teléfonu, corréu electrónicu y web —cuando la ficha oficial lo publica—.
- **Persona de referencia**: el titular/responsable, presidente o conseyeru delegáu que noma la ficha oficial. Si nun consta, vas ver «Consultar organigrama oficial» y l'enllace a la fonte.
- **Estáu** (activa o en liquidación), **fonte oficial** (URL) y **fecha de verificación**.

> 💡 Piensa en cada entidá como una **tarxeta de visita** guardada nun caxón. Buscar ye atopar la tarxeta correuta.

## Les zones: teclea les sos iniciales

Los datos tan en **carpetes separaes por zona**, y cada zona ábrese tecleando'l so **códigu de 3 lletres**: pa **Mad**rid teclea **`mad`** (como habrás adivináu 😉), pa **Est**remadura `ext`, pal Principáu d'**Ast**uries `ast`.

| Códigu | Zona | Nº | Onde tan los sos datos |
|---|---|---|
| `mad` | Comunidá de Madrid | 92 | `data/mad/mad.csv` |
| `ext` | Estremadura | 45 | `data/ext/ext.csv` |
| `ast` | Principáu d'Asturies | 53 | `data/ast/ast.csv` |

Catálogu completu en `data/zonas.csv` y en [`ZONAS.md`](ZONAS.md). Tres formes equivalentes d'abrir una zona: (1) escribe solo `mad` nel buscador de la ventana —o escoyi `mad — Comunidad de Madrid` nel desplegable «Zona»—; (2) `--zona mad` na consola (tamién val el nome completu); (3) `mad` a secas, `zona mad` o `zonas` na consola interactiva.

> 💡 Teclear **solo'l códigu** (`mad`, `ext`, `ast`) en cualquier buscador equivale a filtrar por esa zona. `mad agua` yá nun ye «solo un códigu»: busca pallabres en tolos campos.

## 3. Primer puesta en marcha

### En Linux (Java)
 Precises Java 17 o superior (`java -version`). Dende la carpeta onde descomprimisti'l ZIP:
```bash
java -jar paginas-amarillas-empresas-publicas-madrid-extremadura-asturias-1.0.0-jar-with-dependencies.jar
```
Ábrese una ventana. ¡Ya ta! Ensin argumentos, el programa siempres abre la ventana gráfica.

### En Windows (.NET)
Precises Windows 10/11 de 64 bits. Nun fai falta instalar nada más: fai doble clic en `PaginasAmarillas-EmpresasPublicasMadExtAst.exe` (versión autónoma "to n'unu" de la release).

## 4. Buscar pasu a pasu (ventana gráfica)

1. **Escribi en «Testu a buscar»** una pallabra: `metro`, `agua`, `vivien`, `IMDEA`…
   - Da igual que pongas acentos o mayúscules: `television` atopá «Radio Televisión Madrid».
   - Si escribes varies pallabres (`canal agua`), tienen qu'apaecer **toes** (en cualesquier campu).
2. **Filtra** colos desplegables «Zona», «Tipu» y «Ámbitu» (p. ex. Zona = *ast — Principado de Asturias*, Tipu = *Fundación*).
3. **Calca una empresa** de la llista: abaxo vas ver la so ficha completa con teléfonu, corréu, persona de referencia, fonte oficial y fecha de verificación.
4. **Esportar…** guarda la llista visible nun ficheru CSV o JSON pa usalu nuna fueya de cálculu.

Exemplos guiaos: 🔎 `mad` → les 92 entidaes madrileñes (Metro de Madrid, Canal de Isabel II, hospitales, universidaes…). 🔎 `ext` → les 45 entidaes estremaes: Serviciu Estrameñu de Salú, Universidá d'Estremadura, GPEX, CEXMA… 🔎 `ast` → les 53 entidaes asturianes: SESPA, SERIDA, Universidá d'Uviéu, RTPA… 🔎 `metro` → Metro de Madrid, S.A. (91 379 88 00). 🔎 `canal agua` → Canal de Isabel II (ente públicu y sociedá), Canal Extensia, Canal Gestión Lanzarote, Fundación Canal. 🔎 Tipu = *Universidad pública* → les ocho universidaes públiques: seis madrileñes, la d'Estremadura y la d'Uviéu.

## 5. Buscar dende la consola

```bash
java -jar paginas.jar --buscar "canal agua" --detalle   # toes les pallabres han coincidir, fiches completes
java -jar paginas.jar --persona "Jorge Rodrigo"         # solo persones de referencia
java -jar paginas.jar --listar --tipo "Fundación"       # llista filtrada por tipu
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --cli                             # consola interactiva: buscar/llistar/ayuda/salir
java -jar paginas.jar --ayuda                           # toes les opciones
```
La consola .NET (`PaginasAmarillas.Cli`) acepta les mesmes opciones y comparte la lóxica de la ventana de Windows; ye útil pa pruebes y automatización.

## 6. Camudar l'idioma

La interfaz ta en **cuatro idiomes**. Na ventana, usa'l selector «Idioma»; na consola: `--idioma es|en|eu|ast` (español, inglés, euskera, asturianu/bable).

## 7. Entender la ficha d'una empresa

Exemplu (Canal de Isabel II, S.A.): Códigu de zona = `mad` · Tipu = sociedá mercantil pública · Ámbitu = Comunidá de Madrid · Sector d'actividá = agua potable y saneamientu · Teléfonu 91 545 12 34 · Corréu contacto@canaldeisabelsegunda.es · Persona de referencia según la ficha oficial · **Fonte oficial**: enllace a la so ficha nel Portal de Tresparencia — **verifica siempres esa fonte** pa confirmar que'l datu sigue vixente.

## 8. Privacidá y bon usu

- Les persones citaes son **responsables públicos** (altos cargos o titulares) según fiches oficiales públiques: nun s'inclúin teléfonu nin corréu personales.
- Los datos son una **semeya** (Madrid: 2026-12-11; Estremadura y Asturies: 2026-12-13). Los cargos y teléfonu camuden: verifica na fonte enllazada enantes d'usar un datu pa xestiones oficiales, contratación o unvíos.
- El programa funcione **ensin conexión**: buscar, filtrar y esportar ocurre en to ordenador. Solo l'anovamientu de datos (`tools/clasificar_por_zona.py`) consulta internet.

## 9. Pa curiosos: compilar y comprobar

```bash
java -jar paginas.jar --self-test     # 15 comprobaciones automátiques (versión Java)
PaginasAmarillas.Cli --self-test      # les mesmes 15 comprobaciones (.NET)
cd java && mvn test                   # pruebes JUnit 5 de la versión Java
```
Si daqué falla, el códigu de salida ye distintu de cero y el mensaxe esplícalo qué pasó (p. ex. si nun alcuentra'l ficheru de datos suxer `--datos <ruta>` o la variable `PAGINAS_AMARILLAS_DATOS`).

## 10. Anovar los datos

```bash
python3 tools/clasificar_por_zona.py
```
L'script valida les carpetes por zona (`data/mad/`, `data/ext/`, `data/ast/`) y rexenera el consolidáu `data/empresas_publicas_madrid_extremadura_asturias.csv` y `.json`. Dambes aplicaciones (Java y .NET) lleen **esi mesmu ficheru**, asina qu'un solu anovamientu sirve pa dambes.


Cada zona vive na so carpeta (`data/<cod>/<cod>.csv`). Pa **añadir o correxir** una entidá, edítala nel CSV de la so zona (respetando'l `codigo_zona` de la carpeta) y rexenera'l consolidáu:

```bash
python3 tools/clasificar_por_zona.py           # valida toles carpetes y rexenera data/empresas_publicas_madrid_extremadura_asturias.csv/.json
python3 tools/clasificar_por_zona.py --check   # solo validar (tamién lo executa la CI)
```

Dambes aplicaciones (Java y .NET) lleen **esi mesmu consolidáu**, asina qu'un solu anovamientu sirve pa dambes. Y si borres el consolidáu, dambos programes saben lleer direutamente les carpetes por zona (`data/mad/mad.csv`, …).

## 11. Exercicios proposos

1. Escribi solo `mad` nel buscador. ¿Cuántes entidaes hai? ¿Y con `ext` o `ast`?
2. Atopa'l teléfonu de Metro de Madrid y del SESPA (zona `ast`). ¿En qué ámbitu tán?
2. Busca «IMDEA» y llista mentalmente qué institutos apaecen. ¿Qué tipu d'entidaes son?
3. Busca por persona: ¿qué empreses tienen a Jorge Rodrigo Domínguez como titular/presidente según la so ficha?
4. Esporta a CSV toes les fundaciones (`--listar --tipo Fundación --exportar fundaciones.csv`) y ábrelo na to fueya de cálculu.
5. Camuda l'idioma a euskera o asturianu y repite la busca `metro`. ¿Atopa lo mesmo? (Sí: los datos nun camuden, solo la interfaz.)
6. Compila la versión Java dende'l códigu (`cd java && mvn package`) y executa `--self-test` sobre'l to JAR.

## 12. Onde ta cada cosa

| Carpeta | Conteníu |
|---|---|
| `data/` | La base de datos compartida (CSV + JSON) |
| `java/` | Programa pa Linux (Java/Swing + consola) |
| `dotnet/PaginasAmarillas.Windows/` | Programa pa Windows (.NET/WinForms) |
| `dotnet/PaginasAmarillas.Core/` | Lóxica común (buscador, idiomes, pruebes) |
| `dotnet/PaginasAmarillas.Cli/` | Consola .NET (útil pa pruebes) |
| `tools/` | Estractor de datos oficiales |
| `docs/` | Esta guía y los README nos cuatro idiomes |

¡A buscar! 🟡
