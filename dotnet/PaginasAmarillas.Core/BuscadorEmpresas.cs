using System.Globalization;
using System.Reflection;
using System.Text;

namespace PaginasAmarillas.Core;

/// <summary>
/// Carga los datos (CSV consolidado compartido con la versión Java, generado
/// desde las carpetas por zona «data/&lt;codigo&gt;/») y busca entidades por
/// texto libre (sin distinguir mayúsculas ni acentos), por zona (código de
/// 3 letras: «mad», «ext», «ast»), por tipo, por ámbito y por persona.
/// </summary>
public sealed class BuscadorEmpresas
{
    private readonly List<Empresa> _empresas;
    public BuscadorEmpresas(IEnumerable<Empresa> empresas) => _empresas = empresas.ToList();

    public int Total => _empresas.Count;
    public IReadOnlyList<Empresa> Todas => _empresas;

    /// <summary>Minúsculas y sin diacríticos: «television» encuentra «Televisión».</summary>
    public static string Normalizar(string? texto)
    {
        if (string.IsNullOrWhiteSpace(texto)) return "";
        var forma = texto.Normalize(NormalizationForm.FormD);
        var sb = new StringBuilder(forma.Length);
        foreach (var c in forma)
            if (CharUnicodeInfo.GetUnicodeCategory(c) != UnicodeCategory.NonSpacingMark)
                sb.Append(char.ToLowerInvariant(c));
        return sb.ToString().Trim();
    }

    /// <summary>Busca todas las palabras de la consulta (en cualquier campo). Vacía = todas.
    /// Si la consulta es solo un código de zona («mad»), filtra por esa zona.</summary>
    public IEnumerable<Empresa> Buscar(string? consulta)
    {
        var zona = CatalogoZonas.CodigoDeConsulta(consulta);
        if (zona != "" && Normalizar(consulta) == zona) return BuscarPorZona(zona);
        if (string.IsNullOrWhiteSpace(consulta)) return _empresas;
        var palabras = Normalizar(consulta).Split(' ', StringSplitOptions.RemoveEmptyEntries);
        return _empresas.Where(e => palabras.All(p => e.TextoBuscable().Contains(p)));
    }

    /// <summary>Busca por zona: código de 3 letras («mad»), etiqueta «mad — Comunidad de Madrid…»
    /// o nombre de la zona. Es la forma de «teclear las iniciales de la zona».</summary>
    public IEnumerable<Empresa> BuscarPorZona(string? texto)
    {
        var codigo = CatalogoZonas.CodigoDeConsulta(texto);
        if (codigo == "")
        {
            if (string.IsNullOrWhiteSpace(texto)) return _empresas;
            var q = Normalizar(texto);
            return _empresas.Where(e => Normalizar(e.CodigoZona + " " + e.SectorActividad).Contains(q));
        }
        return _empresas.Where(e => string.Equals(e.CodigoZona, codigo, StringComparison.OrdinalIgnoreCase));
    }

    /// <summary>Busca solo en el campo «persona de referencia».</summary>
    public IEnumerable<Empresa> BuscarPorPersona(string? texto)
    {
        if (string.IsNullOrWhiteSpace(texto)) return _empresas;
        var q = Normalizar(texto);
        return _empresas.Where(e => Normalizar(e.PersonaReferencia).Contains(q));
    }

    /// <summary>Filtra por tipo y/o ámbito (vacío = sin filtro).</summary>
    public IEnumerable<Empresa> Filtrar(IEnumerable<Empresa> baseDatos, string? tipo, string? ambito) =>
        Filtrar(baseDatos, tipo, ambito, "");

    /// <summary>Filtra por tipo, ámbito y/o zona (código de 3 letras o etiqueta del desplegable).</summary>
    public IEnumerable<Empresa> Filtrar(IEnumerable<Empresa> baseDatos, string? tipo, string? ambito, string? zona)
    {
        var codigo = CatalogoZonas.CodigoDeConsulta(zona);
        return baseDatos.Where(e =>
            (string.IsNullOrWhiteSpace(tipo) || string.Equals(e.Tipo, tipo, StringComparison.OrdinalIgnoreCase)) &&
            (string.IsNullOrWhiteSpace(ambito) || string.Equals(e.Ambito, ambito, StringComparison.OrdinalIgnoreCase)) &&
            (codigo == "" || string.Equals(e.CodigoZona, codigo, StringComparison.OrdinalIgnoreCase)));
    }

    /// <summary>Códigos de zona presentes en los datos, en el orden del catálogo.</summary>
    public List<string> Zonas() =>
        CatalogoZonas.Catalogo.Select(e => e.Codigo).Where(c => _empresas.Any(x => string.Equals(x.CodigoZona, c, StringComparison.OrdinalIgnoreCase))).ToList();

    public List<string> Tipos() => _empresas.Select(e => e.Tipo).Distinct().OrderBy(s => s, StringComparer.OrdinalIgnoreCase).ToList();
    public List<string> Ambitos() => _empresas.Select(e => e.Ambito).Distinct().OrderBy(s => s, StringComparer.OrdinalIgnoreCase).ToList();

    // ---------- Carga ----------
    /// <summary>Busca el CSV en: ruta explícita, variable de entorno, ./data, ../data y recurso incrustado.</summary>
    public static BuscadorEmpresas Cargar(string? rutaExplicita)
    {
        var candidatos = new List<string>();
        if (!string.IsNullOrWhiteSpace(rutaExplicita)) candidatos.Add(rutaExplicita);
        var env = Environment.GetEnvironmentVariable("PAGINAS_AMARILLAS_DATOS");
        if (!string.IsNullOrWhiteSpace(env)) candidatos.Add(env);
        var env2 = Environment.GetEnvironmentVariable("PAGINAS_ZONAS_DATOS");
        if (!string.IsNullOrWhiteSpace(env2)) candidatos.Add(env2);
        var dirExe = AppContext.BaseDirectory;
        candidatos.Add(Path.Combine(dirExe, "data", "empresas_publicas_madrid_extremadura_asturias.csv"));
        candidatos.Add(Path.Combine(dirExe, "empresas_publicas_madrid_extremadura_asturias.csv"));
        candidatos.Add(Path.Combine(Directory.GetCurrentDirectory(), "data", "empresas_publicas_madrid_extremadura_asturias.csv"));
        candidatos.Add(Path.Combine(Directory.GetCurrentDirectory(), "..", "data", "empresas_publicas_madrid_extremadura_asturias.csv"));
        candidatos.Add(Path.Combine(Directory.GetCurrentDirectory(), "..", "..", "data", "empresas_publicas_madrid_extremadura_asturias.csv"));

        foreach (var c in candidatos)
        {
            if (Directory.Exists(c)) return new BuscadorEmpresas(LeerCsvDeCarpeta(c));
            if (File.Exists(c))
                return new BuscadorEmpresas(LeerCsv(File.OpenRead(c)));
        }
        // Respaldo: carpetas por zona data/<codigo>/<codigo>.csv junto al ejecutable o en el cwd
        foreach (var baseData in new[]
                 {
                     Path.Combine(dirExe, "data"), Path.Combine(Directory.GetCurrentDirectory(), "data"),
                     Path.Combine(Directory.GetCurrentDirectory(), "..", "data"),
                     Path.Combine(Directory.GetCurrentDirectory(), "..", "..", "data"),
                 })
        {
            var todas = LeerCsvDeCarpetasPorZona(baseData);
            if (todas.Count > 0) return new BuscadorEmpresas(todas);
        }

        // Recurso incrustado en este ensamblado (funciona sin ficheros externos)
        var asm = typeof(BuscadorEmpresas).Assembly;
        var nombreRecurso = asm.GetManifestResourceNames()
            .FirstOrDefault(n => n.EndsWith("empresas_publicas_madrid_extremadura_asturias.csv", StringComparison.OrdinalIgnoreCase));
        if (nombreRecurso != null)
        {
            using var s = asm.GetManifestResourceStream(nombreRecurso)!;
            return new BuscadorEmpresas(LeerCsv(s));
        }
        throw new FileNotFoundException(
            "No se encuentra empresas_publicas_madrid_extremadura_asturias.csv. Copia el CSV junto al programa, usa --datos <ruta> o la variable PAGINAS_AMARILLAS_DATOS.");
    }

    /// <summary>Lee todos los CSV (ordenados) de una carpeta (p. ej. data/mad).</summary>
    public static List<Empresa> LeerCsvDeCarpeta(string carpeta)
    {
        var outp = new List<Empresa>();
        foreach (var f in Directory.GetFiles(carpeta, "*.csv").OrderBy(x => x))
            outp.AddRange(LeerCsv(File.OpenRead(f)));
        return outp;
    }

    /// <summary>Lee data/&lt;cod&gt;/&lt;cod&gt;.csv de cada subcarpeta de zona, en orden de código.</summary>
    public static List<Empresa> LeerCsvDeCarpetasPorZona(string baseData)
    {
        var outp = new List<Empresa>();
        if (!Directory.Exists(baseData)) return outp;
        foreach (var sub in Directory.GetDirectories(baseData).OrderBy(x => x))
        {
            var cod = Path.GetFileName(sub);
            var f = Path.Combine(sub, cod + ".csv");
            if (File.Exists(f)) outp.AddRange(LeerCsv(File.OpenRead(f)));
        }
        return outp;
    }

    public static List<Empresa> LeerCsv(Stream entrada)
    {
        var resultado = new List<Empresa>();
        using var reader = new StreamReader(entrada, Encoding.UTF8);
        var cabecera = reader.ReadLine();
        if (cabecera == null) return resultado;
        var cols = ParsearLineaCsv(cabecera);
        var idx = new Dictionary<string, int>(StringComparer.OrdinalIgnoreCase);
        for (int i = 0; i < cols.Count; i++) idx[cols[i].Trim()] = i;

        string campoDe(List<string> v, string nombre) =>
            idx.TryGetValue(nombre, out var i) && i < v.Count ? v[i] : "";

        string? linea;
        var registro = new StringBuilder();
        bool dentroComillas = false;
        while ((linea = reader.ReadLine()) != null)
        {
            if (registro.Length > 0) registro.Append('\n');
            registro.Append(linea);
            foreach (var c in linea) if (c == '"') dentroComillas = !dentroComillas;
            if (dentroComillas) continue;
            var v = ParsearLineaCsv(registro.ToString());
            registro.Clear();
            if (v.Count < 2 || string.IsNullOrWhiteSpace(v[0])) continue;
            var organismo = campoDe(v, "organismo_adscripcion").Trim();
            if (organismo == "") organismo = campoDe(v, "consejeria_adscripcion").Trim(); // compat. v1 Madrid
            resultado.Add(new Empresa
            {
                Id = int.TryParse(campoDe(v, "id"), out var id) ? id : 0,
                CodigoZona = campoDe(v, "codigo_zona").Trim().ToLowerInvariant(),
                Nombre = campoDe(v, "nombre").Trim(), Tipo = campoDe(v, "tipo").Trim(),
                Ambito = campoDe(v, "ambito").Trim(), SectorActividad = campoDe(v, "sector_actividad").Trim(),
                OrganismoAdscripcion = organismo,
                Direccion = campoDe(v, "direccion").Trim(), Telefono = campoDe(v, "telefono").Trim(),
                Email = campoDe(v, "email").Trim(), Web = campoDe(v, "web").Trim(),
                PersonaReferencia = campoDe(v, "persona_referencia").Trim(), Estado = campoDe(v, "estado").Trim(),
                FuenteUrl = campoDe(v, "fuente_url").Trim(), FechaVerificacion = campoDe(v, "fecha_verificacion").Trim(),
            });
        }
        return resultado;
    }

    /// <summary>Parser CSV sencillo con soporte de comillas y comillas dobles escapadas.</summary>
    public static List<string> ParsearLineaCsv(string linea)
    {
        var campos = new List<string>();
        var actual = new StringBuilder();
        bool dentro = false;
        for (int i = 0; i < linea.Length; i++)
        {
            char c = linea[i];
            if (dentro)
            {
                if (c == '"')
                {
                    if (i + 1 < linea.Length && linea[i + 1] == '"') { actual.Append('"'); i++; }
                    else dentro = false;
                }
                else actual.Append(c);
            }
            else if (c == '"' && actual.Length == 0) dentro = true;
            else if (c == ',') { campos.Add(actual.ToString()); actual.Clear(); }
            else actual.Append(c);
        }
        campos.Add(actual.ToString());
        return campos;
    }

    // ---------- Exportación ----------
    public void ExportarCsv(string destino, IEnumerable<Empresa> filas)
    {
        var lineas = new List<string> { Empresa.CabeceraCsv };
        lineas.AddRange(filas.Select(e => e.ACsv()));
        File.WriteAllLines(destino, lineas, Encoding.UTF8);
    }

    public void ExportarJson(string destino, IEnumerable<Empresa> filas)
    {
        var sb = new StringBuilder("[\n");
        var lista = filas.ToList();
        for (int i = 0; i < lista.Count; i++)
        {
            var e = lista[i];
            sb.Append("  {").Append($"\"id\":{e.Id}")
              .Append($",\"codigo_zona\":\"{EscJson(e.CodigoZona)}\"")
              .Append($",\"nombre\":\"{EscJson(e.Nombre)}\"")
              .Append($",\"tipo\":\"{EscJson(e.Tipo)}\"")
              .Append($",\"ambito\":\"{EscJson(e.Ambito)}\"")
              .Append($",\"sector_actividad\":\"{EscJson(e.SectorActividad)}\"")
              .Append($",\"organismo_adscripcion\":\"{EscJson(e.OrganismoAdscripcion)}\"")
              .Append($",\"telefono\":\"{EscJson(e.Telefono)}\"")
              .Append($",\"email\":\"{EscJson(e.Email)}\"")
              .Append($",\"web\":\"{EscJson(e.Web)}\"")
              .Append($",\"persona_referencia\":\"{EscJson(e.PersonaReferencia)}\"")
              .Append($",\"direccion\":\"{EscJson(e.Direccion)}\"")
              .Append($",\"fuente_url\":\"{EscJson(e.FuenteUrl)}\"}}")
              .Append(i + 1 < lista.Count ? ",\n" : "\n");
        }
        sb.Append("]\n");
        File.WriteAllText(destino, sb.ToString(), Encoding.UTF8);
    }

    private static string EscJson(string s) =>
        s.Replace("\\", "\\\\").Replace("\"", "\\\"").Replace("\n", " ").Replace("\r", " ");
}
