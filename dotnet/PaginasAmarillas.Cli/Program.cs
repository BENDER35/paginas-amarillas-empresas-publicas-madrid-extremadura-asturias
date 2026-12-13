using PaginasAmarillas.Core;

// Páginas Amarillas de las Empresas Públicas de Madrid, Extremadura y Asturias — versión .NET (consola)
// La misma lógica que usa la ventana de Windows (PaginasAmarillas.Windows).
//   PaginasAmarillas --zona mad --detalle     (zona de Madrid: teclea «mad»)
//   PaginasAmarillas --buscar "metro transporte"
//   PaginasAmarillas --listar --tipo "Fundación"
//   PaginasAmarillas --persona "Jorge Rodrigo"
//   PaginasAmarillas --self-test

var buscar = ""; var persona = ""; var zona = ""; var tipo = ""; var ambito = ""; var idioma = "es"; var exportar = ""; var datos = "";
bool ayuda = false, listar = false, detalle = false, selfTest = false, zonas = false;

string Siguiente(int i) => i + 1 < args.Length ? args[i + 1] : "";
for (int i = 0; i < args.Length; i++)
{
    var a = args[i];
    switch (a)
    {
        case "--ayuda": case "--help": case "-h": ayuda = true; break;
        case "--buscar": case "-b": buscar = Siguiente(i); i++; break;
        case "--persona": persona = Siguiente(i); i++; break;
        case "--zona": zona = Siguiente(i); i++; break;
        case "--zonas": zonas = true; break;
        case "--tipo": tipo = Siguiente(i); i++; break;
        case "--ambito": ambito = Siguiente(i); i++; break;
        case "--idioma": case "--lang": idioma = Siguiente(i); i++; break;
        case "--datos": datos = Siguiente(i); i++; break;
        case "--exportar": exportar = Siguiente(i); i++; break;
        case "--listar": case "-l": listar = true; break;
        case "--detalle": case "-d": detalle = true; break;
        case "--cli": break;
        case "--self-test": selfTest = true; break;
        default:
            if (a.StartsWith("--buscar=")) buscar = a[9..];
            else if (a.StartsWith("--persona=")) persona = a[10..];
            else if (a.StartsWith("--zona=")) zona = a[7..];
            else if (a.StartsWith("--tipo=")) tipo = a[7..];
            else if (a.StartsWith("--ambito=")) ambito = a[9..];
            else if (a.StartsWith("--idioma=")) idioma = a[9..];
            else if (a.StartsWith("--lang=")) idioma = a[7..];
            else if (a.StartsWith("--datos=")) datos = a[8..];
            else if (a.StartsWith("--exportar=")) exportar = a[11..];
            else if (!a.StartsWith("-")) buscar = a;
            else Console.Error.WriteLine($"Opción desconocida: {a} (usa --ayuda)");
            break;
    }
}

const string AYUDA = """
    Páginas Amarillas de las Empresas Públicas de Madrid, Extremadura y Asturias (.NET)

    Uso sin opciones: consola interactiva.
    En el buscador puedes teclear el código de 3 letras de una zona
    (p. ej. mad = Madrid, ext = Extremadura, ast = Asturias).
      --cli                 consola interactiva (explícito; vale teclear: mad, zona mad, zonas)
      --zona <cod|nombre> filtra por zona: mad, ext, ast (o el nombre completo)
      --zonas             lista las zonas y cuántas entidades tiene cada una
      --buscar <texto>    busca en todos los campos (admite varias palabras;
                          si es un código de zona, p. ej. mad, filtra por esa zona)
      --listar              lista todas las entidades
      --persona <texto>     busca en «persona de referencia»
      --buscar <texto> --detalle   muestra la ficha completa de cada resultado
      --tipo <tipo>         filtra por tipo
      --ambito <ámbito>     filtra por ámbito (Comunidad de Madrid, Extremadura, Principado de Asturias…)
      --idioma es|en|eu|ast idioma de la interfaz (español, inglés, euskera, asturiano/bable)
      --datos <ruta.csv>    usa otro fichero de datos (o una carpeta de zona, p. ej. data/mad)
      --exportar <fichero>  exporta los resultados (.csv o .json) con su código de zona
      --self-test           ejecuta las pruebas automáticas
      --ayuda               esta ayuda

    Ejemplos:
      PaginasAmarillas --zona mad --detalle
      PaginasAmarillas --buscar ext
      PaginasAmarillas --buscar "canal agua"
      PaginasAmarillas --buscar metro --detalle
      PaginasAmarillas --listar --tipo "Fundación" --idioma eu
    """;

if (ayuda) { Console.WriteLine(AYUDA); return 0; }

var t = new Idiomas(idioma);
BuscadorEmpresas buscador;
try { buscador = BuscadorEmpresas.Cargar(string.IsNullOrWhiteSpace(datos) ? null : datos); }
catch (Exception ex) { Console.Error.WriteLine("ERROR: " + ex.Message); return 2; }

if (selfTest) return Pruebas.Ejecutar(buscador) ? 0 : 1;

if (zonas)
{
    Console.WriteLine(t["zonas"] + ":");
    foreach (var e in PaginasAmarillas.Core.CatalogoZonas.Catalogo)
        Console.WriteLine($"  {e.Codigo}  {e.Nombre} ({buscador.BuscarPorZona(e.Codigo).Count()})");
    return 0;
}

void Imprimir(IEnumerable<Empresa> filas)
{
    var r = filas.ToList();
    if (r.Count == 0) { Console.WriteLine(t["sin_resultados"]); return; }
    Console.WriteLine($"{r.Count} {t["resultados"]}:");
    foreach (var e in r)
    {
        Console.WriteLine($"  {e.Id,3}. {Recortar(e.Nombre, 58),-58} | {e.CodigoZona,-3} | {Recortar(e.Tipo, 30),-30} | {(string.IsNullOrWhiteSpace(e.Telefono) ? "-" : e.Telefono)}");
        if (detalle) Console.WriteLine("      " + e.Ficha(t).Replace("\n", "\n      "));
    }
}
static string Recortar(string s, int n) => s.Length > n ? s[..(n - 1)] + "…" : s;

void Exportar(List<Empresa> filas)
{
    if (exportar.EndsWith(".json", StringComparison.OrdinalIgnoreCase)) buscador.ExportarJson(exportar, filas);
    else buscador.ExportarCsv(exportar, filas);
    Console.WriteLine($"Exportado: {Path.GetFullPath(exportar)} ({filas.Count} filas)");
}

string ZonaCodigo()
{
    if (!string.IsNullOrWhiteSpace(zona)) return PaginasAmarillas.Core.CatalogoZonas.CodigoDeConsulta(zona);
    if (PaginasAmarillas.Core.CatalogoZonas.EsCodigo(BuscadorEmpresas.Normalizar(buscar))) return PaginasAmarillas.Core.CatalogoZonas.CodigoDeConsulta(buscar);
    return "";
}

IEnumerable<Empresa> AplicarFiltros()
{
    IEnumerable<Empresa> r = !string.IsNullOrWhiteSpace(persona) ? buscador.BuscarPorPersona(persona)
        : !string.IsNullOrWhiteSpace(zona) ? buscador.BuscarPorZona(zona)
        : !string.IsNullOrWhiteSpace(buscar) ? buscador.Buscar(buscar) // incluye «mad» = zona
        : buscador.Todas;
    return buscador.Filtrar(r, tipo, ambito, ZonaCodigo());
}

if (!string.IsNullOrWhiteSpace(buscar) || listar || !string.IsNullOrWhiteSpace(persona) || !string.IsNullOrWhiteSpace(zona))
{
    var r = AplicarFiltros().ToList();
    Imprimir(r);
    if (!string.IsNullOrWhiteSpace(exportar)) Exportar(r);
    return 0;
}
if (!string.IsNullOrWhiteSpace(exportar)) { Exportar(buscador.Todas.ToList()); return 0; }

// Consola interactiva
Console.WriteLine($"== {t["titulo"]} ==");
Console.WriteLine($"{buscador.Total} {t["cargadas"]}");
Console.WriteLine(t["comandos"]);
while (true)
{
    Console.Write(t["prompt"]);
    var linea = Console.ReadLine();
    if (linea == null) break;
    linea = linea.Trim();
    if (linea == "") continue;
    var bajo = BuscadorEmpresas.Normalizar(linea);
    if (bajo == BuscadorEmpresas.Normalizar(t["salir"]) || bajo is "salir" or "exit" or "quit") break;
    if (bajo == BuscadorEmpresas.Normalizar(t["ayuda"]) || bajo is "ayuda" or "help") { Console.WriteLine(AYUDA); continue; }
    if (bajo is "listar" or "listar todas" or "list") { Imprimir(buscador.Todas); continue; }
    if (bajo is "zonas" or "zones" or "zonak")
    {
        foreach (var e in PaginasAmarillas.Core.CatalogoZonas.Catalogo)
            Console.WriteLine($"  {e.Codigo}  {e.Nombre} ({buscador.BuscarPorZona(e.Codigo).Count()})");
        continue;
    }
    if (bajo.StartsWith("zona ") || bajo.StartsWith("zona:")) { Imprimir(buscador.BuscarPorZona(linea[5..].Trim())); continue; }
    var texto = linea;
    foreach (var pref in new[] { "buscar ", "search ", "bilatu ", "buscar:" })
        if (bajo.StartsWith(BuscadorEmpresas.Normalizar(pref))) { texto = linea[pref.Length..].Trim(); break; }
    Imprimir(buscador.Buscar(texto)); // «mad» a secas = zona de Madrid
}
return 0;
