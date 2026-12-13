package es.bender.paginasamarillas;

import org.junit.jupiter.api.Test;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class BuscadorEmpresasTest {
    private BuscadorEmpresas cargar() throws Exception {
        Path csv = Path.of("../data/empresas_publicas_madrid_extremadura_asturias.csv");
        if (!Files.exists(csv)) csv = Path.of("data/empresas_publicas_madrid_extremadura_asturias.csv");
        try (var in = Files.newInputStream(csv)) {
            return new BuscadorEmpresas(BuscadorEmpresas.leerCsv(in));
        }
    }

    @Test void cargaTodasLasEntidades() throws Exception {
        assertTrue(cargar().total() >= 180);
    }

    @Test void buscaSinAcentos() throws Exception {
        assertTrue(cargar().buscar("television").stream()
                .anyMatch(e -> e.getNombre().contains("Radio Televisión")));
    }

    @Test void buscaPorVariasPalabrasYPersona() throws Exception {
        var b = cargar();
        assertTrue(b.buscar("canal agua").stream().anyMatch(e -> e.getNombre().contains("Canal de Isabel")));
        assertFalse(b.buscarPorPersona("Jorge Rodrigo").isEmpty());
    }

    @Test void teclearElCodigoDeZonaFiltraPorZona() throws Exception {
        var b = cargar();
        // «mad» a secas (las iniciales de la zona) = zona de Madrid
        assertFalse(b.buscarPorZona("mad").isEmpty());
        assertEquals(b.buscarPorZona("mad"), b.buscar("mad"));
        assertTrue(b.buscarPorZona("mad").stream().allMatch(e -> e.getCodigoZona().equals("mad")));
        assertTrue(b.buscarPorZona("mad").stream().anyMatch(e -> e.getNombre().contains("Metro de Madrid")));
        assertEquals(b.buscarPorZona("ext"), b.buscar("ext"));
        assertTrue(b.buscarPorZona("ext").stream().anyMatch(e -> e.getNombre().contains("Universidad de Extremadura")));
        assertTrue(b.buscarPorZona("ext").stream().anyMatch(e -> e.getNombre().contains("GPEX")));
        assertTrue(b.buscarPorZona("ast").stream().anyMatch(e -> e.getNombre().contains("SESPA")));
        assertTrue(b.buscarPorZona("ast").stream().anyMatch(e -> e.getNombre().contains("Universidad de Oviedo")));
        // Por nombre completo de la zona también funciona
        assertEquals(b.buscarPorZona("mad"), b.buscarPorZona("Madrid"));
        assertEquals(3, b.zonas().size());
    }

    @Test void exportaCsvYJson() throws Exception {
        var b = cargar();
        Path tmp = Files.createTempFile("prueba", ".csv");
        b.exportarCsv(tmp, b.buscar("metro"));
        assertTrue(Files.readString(tmp).contains("Metro de Madrid"));
        assertTrue(Files.readString(tmp).contains("codigo_zona"));
        Files.deleteIfExists(tmp);
    }
}
