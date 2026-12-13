namespace PaginasAmarillas.Core;

/// <summary>
/// Catálogo de zonas: cada zona tiene un código de 3 letras (las primeras
/// tres letras de su nombre, sin acentos) y su propio directorio de datos
/// en <c>data/&lt;codigo&gt;/</c>.
/// Ejemplos: para <b>Mad</b>rid se teclea <c>mad</c>; para
/// <b>Ext</b>remadura, <c>ext</c>; para el Principado de <b>Ast</b>urias, <c>ast</c>.
/// Debe coincidir con «data/zonas.csv» (lo comprueba
/// «tools/clasificar_por_zona.py»).
/// </summary>
public static class CatalogoZonas
{
    public sealed record Entrada(string Codigo, string Nombre);

    public static readonly Entrada[] Catalogo =
    [
        new("mad", "Comunidad de Madrid"),
        new("ext", "Extremadura"),
        new("ast", "Principado de Asturias"),
    ];

    private static readonly Dictionary<string, string> PorCodigo =
        Catalogo.ToDictionary(e => e.Codigo, e => e.Nombre);

    /// <summary>Nombre de la zona para un código («mad» → «Comunidad de Madrid»), o «» si no existe.</summary>
    public static string NombreDe(string? codigo) =>
        PorCodigo.TryGetValue((codigo ?? "").Trim().ToLowerInvariant(), out var n) ? n : "";

    /// <summary>¿Es un código de zona conocido (3 letras, p. ej. «mad»)?</summary>
    public static bool EsCodigo(string? texto) =>
        texto != null && PorCodigo.ContainsKey(texto.Trim().ToLowerInvariant());

    /// <summary>
    /// Interpreta un texto tecleado como zona: el código de 3 letras
    /// («mad»), la etiqueta «mad — Comunidad de Madrid…» del desplegable,
    /// o el nombre de la zona (sin acentos). Devuelve el código o «» si no
    /// es una zona. Permite «teclear las iniciales de la zona»: escribir
    /// solo «mad» en el buscador muestra las entidades de Madrid.
    /// </summary>
    public static string CodigoDeConsulta(string? texto)
    {
        if (string.IsNullOrWhiteSpace(texto)) return "";
        var bajo = BuscadorEmpresas.Normalizar(texto.Trim());
        var primero = bajo.Split([' ', '—', ':', '-'], StringSplitOptions.RemoveEmptyEntries).FirstOrDefault() ?? "";
        if (EsCodigo(primero)) return primero;
        if (EsCodigo(bajo)) return bajo;
        foreach (var e in Catalogo)
        {
            var nombre = BuscadorEmpresas.Normalizar(e.Nombre);
            var palabras = nombre.Split([',', ' '], StringSplitOptions.RemoveEmptyEntries);
            if (bajo == nombre || palabras.Contains(bajo) ||
                nombre.StartsWith(bajo + " ") || nombre.StartsWith(bajo + ","))
                return e.Codigo;
        }
        return "";
    }
}
