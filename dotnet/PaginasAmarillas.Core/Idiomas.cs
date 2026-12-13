namespace PaginasAmarillas.Core;

/// <summary>Textos de interfaz en español, inglés, euskera y asturiano (bable).</summary>
public sealed class Idiomas
{
    public static readonly string[] Codigos = { "es", "en", "eu", "ast" };
    public string Codigo { get; }
    private readonly Dictionary<string, string> _t;

    private static Dictionary<string, string> Es() => new()
    {
        ["titulo"] = "Páginas Amarillas de las Empresas Públicas de Madrid, Extremadura y Asturias",
        ["buscar"] = "Texto a buscar (nombre, zona, teléfono, persona…)",
        ["listar"] = "Listar todas", ["resultados"] = "resultados", ["sin_resultados"] = "Sin resultados para esa búsqueda.",
        ["salir"] = "salir", ["ayuda"] = "ayuda", ["tipo"] = "Tipo", ["ambito"] = "Ámbito",
        ["sector"] = "Sector / actividad", ["codigo_zona"] = "Código de zona (3 letras)", ["zonas"] = "Zona", ["todas_zonas"] = "Todas las zonas", ["consejeria"] = "Organismo de adscripción",
        ["direccion"] = "Dirección", ["telefono"] = "Teléfono", ["email"] = "Correo electrónico",
        ["web"] = "Web", ["persona"] = "Persona de referencia", ["estado"] = "Estado",
        ["fuente"] = "Fuente oficial", ["fecha"] = "Fecha de verificación",
        ["todos_tipos"] = "Todos los tipos", ["todos_ambitos"] = "Todos los ámbitos",
        ["idioma"] = "Idioma", ["exportar"] = "Exportar…",
        ["escribe_busqueda"] = "Escribe algo y pulsa Enter o «Buscar».",
        ["comandos"] = "Comandos interactivos:  buscar <texto> | mad (zona) | zona mad | listar | zonas | ayuda | salir",
        ["prompt"] = "buscar> ", ["cargadas"] = "entidades cargadas",
    };

    private static Dictionary<string, string> En() => new()
    {
        ["titulo"] = "Yellow Pages of the Public Companies of Madrid, Extremadura and Asturias",
        ["buscar"] = "Text to search (name, zone, phone, person…)",
        ["listar"] = "List all", ["resultados"] = "results", ["sin_resultados"] = "No results for that search.",
        ["salir"] = "quit", ["ayuda"] = "help", ["tipo"] = "Type", ["ambito"] = "Scope",
        ["sector"] = "Sector / activity", ["codigo_zona"] = "Zone code (3 letters)", ["zonas"] = "Zone", ["todas_zonas"] = "All zones", ["consejeria"] = "Parent body",
        ["direccion"] = "Address", ["telefono"] = "Phone", ["email"] = "Email",
        ["web"] = "Website", ["persona"] = "Reference person", ["estado"] = "Status",
        ["fuente"] = "Official source", ["fecha"] = "Verification date",
        ["todos_tipos"] = "All types", ["todos_ambitos"] = "All scopes",
        ["idioma"] = "Language", ["exportar"] = "Export…",
        ["escribe_busqueda"] = "Type something and press Enter or «Search».",
        ["comandos"] = "Interactive commands:  search <text> | mad (zone) | zona mad | list | zones | help | quit",
        ["prompt"] = "search> ", ["cargadas"] = "entities loaded",
    };

    private static Dictionary<string, string> Eu() => new()
    {
        ["titulo"] = "Madril, Extremadura eta Asturiaseko Enpresa Publikoen Orrialde Horiak",
        ["buscar"] = "Bilatu beharreko testua (izena, zona, telefonoa, pertsona…)",
        ["listar"] = "Zerrendatu dena", ["resultados"] = "emaitza", ["sin_resultados"] = "Ez dago emaitzarik bilaketa horretarako.",
        ["salir"] = "irten", ["ayuda"] = "laguntza", ["tipo"] = "Mota", ["ambito"] = "Eremua",
        ["sector"] = "Sektorea / jarduera", ["codigo_zona"] = "Zona-kodea (3 letra)", ["zonas"] = "Zona", ["todas_zonas"] = "Zona guztiak", ["consejeria"] = "Atxikipeneko erakundea",
        ["direccion"] = "Helbidea", ["telefono"] = "Telefonoa", ["email"] = "Posta elektronikoa",
        ["web"] = "Webgunea", ["persona"] = "Erreferentziazko pertsona", ["estado"] = "Egoera",
        ["fuente"] = "Iturri ofiziala", ["fecha"] = "Egiaztapen-data",
        ["todos_tipos"] = "Mota guztiak", ["todos_ambitos"] = "Eremu guztiak",
        ["idioma"] = "Hizkuntza", ["exportar"] = "Esportatu…",
        ["escribe_busqueda"] = "Idatzi zerbait eta sakatu Sartu edo «Bilatu».",
        ["comandos"] = "Elkarrekintza-komandoak:  bilatu <testua> | mad (zona) | zona mad | zerrendatu | zonak | laguntza | irten",
        ["prompt"] = "bilatu> ", ["cargadas"] = "entitate kargatuak",
    };

    private static Dictionary<string, string> Ast() => new()
    {
        ["titulo"] = "Páxines Amarilles de les Empreses Públiques de Madrid, Estremadura y Asturies",
        ["buscar"] = "Testu a buscar (nome, zona, teléfonu, persona…)",
        ["listar"] = "Llistar toes", ["resultados"] = "resultaos", ["sin_resultados"] = "Nun hai resultadu pa esa busca.",
        ["salir"] = "salir", ["ayuda"] = "ayuda", ["tipo"] = "Tipu", ["ambito"] = "Ámbitu",
        ["sector"] = "Sector / actividá", ["codigo_zona"] = "Códigu de zona (3 lletres)", ["zonas"] = "Zona", ["todas_zonas"] = "Toles zones", ["consejeria"] = "Organismu d'adscripción",
        ["direccion"] = "Direición", ["telefono"] = "Teléfonu", ["email"] = "Corréu electrónicu",
        ["web"] = "Web", ["persona"] = "Persona de referencia", ["estado"] = "Estáu",
        ["fuente"] = "Fonte oficial", ["fecha"] = "Fecha de verificación",
        ["todos_tipos"] = "Toos los tipos", ["todos_ambitos"] = "Toos los ámbbitos",
        ["idioma"] = "Idioma", ["exportar"] = "Esportar…",
        ["escribe_busqueda"] = "Escribi daqué y calca Enter o «Buscar».",
        ["comandos"] = "Comandos interactivos:  buscar <testu> | mad (zona) | zona mad | llistar | zones | ayuda | salir",
        ["prompt"] = "buscar> ", ["cargadas"] = "entidaes cargaes",
    };

    public Idiomas(string? codigo)
    {
        var c = (codigo ?? "").Trim().ToLowerInvariant();
        Codigo = c.StartsWith("en") ? "en"
            : c.StartsWith("eu") || c.StartsWith("ba") ? "eu"
            : c.StartsWith("ast") || c.StartsWith("bable") ? "ast" : "es";
        _t = Codigo switch { "en" => En(), "eu" => Eu(), "ast" => Ast(), _ => Es() };
    }

    public string this[string clave] => _t.TryGetValue(clave, out var v) ? v : clave;

    public static string NombreVisible(string codigo) => codigo switch
    {
        "en" => "English", "eu" => "Euskara", "ast" => "Asturianu (bable)", _ => "Español"
    };
}
