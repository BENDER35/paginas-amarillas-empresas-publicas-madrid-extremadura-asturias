namespace PaginasAmarillas.Core;

/// <summary>Pruebas automáticas compartidas (se ejecutan con --self-test).</summary>
public static class Pruebas
{
    public static bool Ejecutar(BuscadorEmpresas b)
    {
        bool ok = true;
        bool Comprobar(string nombre, bool condicion, string detalle = "")
        {
            Console.WriteLine((condicion ? "  ✓ " : "  ✗ FALLO ") + nombre + (detalle == "" ? "" : $"  [{detalle}]"));
            return condicion;
        }

        ok &= Comprobar("carga >= 180 entidades", b.Total >= 180, $"total={b.Total}");
        ok &= Comprobar("zona 'mad' (Madrid) contiene Metro de Madrid",
            b.BuscarPorZona("mad").Any(e => e.Nombre.Contains("Metro de Madrid")));
        ok &= Comprobar("buscar 'mad' a secas = zona de Madrid",
            b.Buscar("mad").SequenceEqual(b.BuscarPorZona("mad")));
        ok &= Comprobar("zona 'ext' contiene Universidad de Extremadura y GPEX",
            b.BuscarPorZona("ext").Any(e => e.Nombre.Contains("Universidad de Extremadura")) &&
            b.BuscarPorZona("ext").Any(e => e.Nombre.Contains("GPEX")));
        ok &= Comprobar("zona 'ast' contiene SESPA y Universidad de Oviedo",
            b.BuscarPorZona("ast").Any(e => e.Nombre.Contains("SESPA")) &&
            b.BuscarPorZona("ast").Any(e => e.Nombre.Contains("Universidad de Oviedo")));
        ok &= Comprobar("buscar 'ext' a secas = zona de Extremadura",
            b.Buscar("ext").SequenceEqual(b.BuscarPorZona("ext")));
        ok &= Comprobar("las 3 zonas del catálogo tienen entidades",
            CatalogoZonas.Catalogo.All(e => b.BuscarPorZona(e.Codigo).Any()), $"zonas={b.Zonas().Count}");
        ok &= Comprobar("buscar 'metro' encuentra Metro de Madrid",
            b.Buscar("metro").Any(e => e.Nombre.Contains("Metro de Madrid")));
        ok &= Comprobar("buscar sin acentos 'television' encuentra Radio Televisión Madrid",
            b.Buscar("television").Any(e => e.Nombre.Contains("Radio Televisión")));
        ok &= Comprobar("buscar 'canal agua' (multi-palabra)",
            b.Buscar("canal agua").Any(e => e.Nombre.Contains("Canal de Isabel")));
        ok &= Comprobar("buscar por persona 'Jorge Rodrigo'", b.BuscarPorPersona("Jorge Rodrigo").Any());
        ok &= Comprobar("filtro tipo=Fundación > 10", b.Filtrar(b.Todas, "Fundación", "").Count() > 10);
        ok &= Comprobar("al menos 40 con teléfono", b.Todas.Count(e => !string.IsNullOrWhiteSpace(e.Telefono)) >= 40);
        try
        {
            var tmpCsv = Path.GetTempFileName() + ".csv";
            var tmpJson = Path.GetTempFileName() + ".json";
            b.ExportarCsv(tmpCsv, b.Buscar("metro"));
            b.ExportarJson(tmpJson, b.BuscarPorZona("mad"));
            ok &= Comprobar("exportar CSV/JSON con código de zona",
                File.ReadAllText(tmpCsv).Contains("codigo_zona") &&
                File.ReadAllText(tmpJson).Contains("\"codigo_zona\":\"mad\""));
            File.Delete(tmpCsv); File.Delete(tmpJson);
            ok &= Comprobar("idiomas es/en/eu/ast cargan",
                new Idiomas("eu")["buscar"].Contains("Bilatu") && new Idiomas("ast")["titulo"].Contains("Páxines"));
        }
        catch (Exception ex) { ok &= Comprobar("exportar sin excepción", false, ex.Message); }

        Console.WriteLine(ok ? "SELF-TEST: OK ✅" : "SELF-TEST: FALLO ❌");
        return ok;
    }
}
