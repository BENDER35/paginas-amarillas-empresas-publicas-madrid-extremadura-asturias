package es.bender.paginasamarillas;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.text.Normalizer;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Carga los datos (CSV consolidado compartido con la versión .NET, generado
 * desde las carpetas por zona {@code data/<codigo>/}) y busca entidades
 * por texto libre (sin distinguir mayúsculas ni acentos), por zona
 * (código de 3 letras: «mad», «ext», «ast»), por tipo, por ámbito y por
 * persona de referencia.
 */
public class BuscadorEmpresas {

    private final List<Empresa> empresas;

    public BuscadorEmpresas(List<Empresa> empresas) {
        this.empresas = List.copyOf(empresas);
    }

    public int total() { return empresas.size(); }
    public List<Empresa> todas() { return empresas; }

    /** Minúsculas y sin diacríticos: «television» encuentra «Televisión». */
    public static String normalizar(String texto) {
        if (texto == null) return "";
        return Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}+", "")
                .toLowerCase(Locale.ROOT)
                .trim();
    }

    /**
     * Busca todas las palabras de la consulta (en cualquier campo).
     * Consulta vacía = todas. Ejemplo: buscar("metro transporte").
     * Si la consulta es solo un código de zona («mad»),
     * se interpreta como esa zona (ver buscarPorZona).
     */
    public List<Empresa> buscar(String consulta) {
        String zona = Zonas.codigoDeConsulta(consulta);
        if (!zona.isEmpty() && normalizar(consulta).equals(zona)) return buscarPorZona(zona);
        if (consulta == null || consulta.isBlank()) return empresas;
        String[] palabras = normalizar(consulta).split("\\s+");
        return empresas.stream()
                .filter(e -> Arrays.stream(palabras).allMatch(p -> e.textoBuscable().contains(p)))
                .collect(Collectors.toList());
    }

    /**
     * Busca por zona: acepta el código de 3 letras («mad»), la etiqueta
     * «mad — Comunidad de Madrid…» del desplegable o el nombre de la zona.
     * Es la forma de «teclear las iniciales de la zona».
     */
    public List<Empresa> buscarPorZona(String texto) {
        String codigo = Zonas.codigoDeConsulta(texto);
        if (codigo.isEmpty()) {
            // Último recurso: subcadena del campo sector_actividad/código.
            String q = normalizar(texto);
            if (q.isEmpty()) return empresas;
            return empresas.stream()
                    .filter(e -> normalizar(e.getCodigoZona() + " " + e.getSectorActividad()).contains(q))
                    .collect(Collectors.toList());
        }
        final String c = codigo;
        return empresas.stream()
                .filter(e -> e.getCodigoZona().equalsIgnoreCase(c))
                .collect(Collectors.toList());
    }

    /** Busca solo en el campo «persona de referencia». */
    public List<Empresa> buscarPorPersona(String texto) {
        if (texto == null || texto.isBlank()) return empresas;
        String q = normalizar(texto);
        return empresas.stream()
                .filter(e -> normalizar(e.getPersonaReferencia()).contains(q))
                .collect(Collectors.toList());
    }

    /** Filtra por tipo y/o ámbito (valores exactos de los desplegables; vacío = sin filtro). */
    public List<Empresa> filtrar(List<Empresa> base, String tipo, String ambito) {
        return filtrar(base, tipo, ambito, "");
    }

    /** Filtra por tipo, ámbito y/o zona (código de 3 letras o etiqueta del desplegable). */
    public List<Empresa> filtrar(List<Empresa> base, String tipo, String ambito, String zona) {
        String codigo = Zonas.codigoDeConsulta(zona);
        return base.stream()
                .filter(e -> tipo == null || tipo.isBlank() || e.getTipo().equalsIgnoreCase(tipo))
                .filter(e -> ambito == null || ambito.isBlank() || e.getAmbito().equalsIgnoreCase(ambito))
                .filter(e -> codigo.isEmpty() || e.getCodigoZona().equalsIgnoreCase(codigo))
                .collect(Collectors.toList());
    }

    public List<String> tipos() {
        return empresas.stream().map(Empresa::getTipo).distinct().sorted().collect(Collectors.toList());
    }

    public List<String> ambitos() {
        return empresas.stream().map(Empresa::getAmbito).distinct().sorted().collect(Collectors.toList());
    }

    /** Códigos de zona presentes en los datos, en el orden del catálogo. */
    public List<String> zonas() {
        Set<String> presentes = empresas.stream().map(Empresa::getCodigoZona)
                .filter(c -> !c.isBlank()).collect(Collectors.toSet());
        List<String> r = new ArrayList<>();
        for (Zonas.Entrada e : Zonas.CATALOGO) if (presentes.contains(e.codigo())) r.add(e.codigo());
        presentes.forEach(c -> { if (!r.contains(c)) r.add(c); });
        return r;
    }

    // ---------- Carga ----------
    /**
     * Busca el CSV consolidado en: ruta explícita, ./data, ../data, ../../data
     * y en el classpath/JAR. Si la ruta explícita es una carpeta (p. ej.
     * {@code data/mad}), se cargan todos sus CSV. Si no se encuentra el
     * consolidado pero existe una carpeta {@code data} con subcarpetas de
     * zona, se cargan todos los CSV de zona en orden.
     */
    public static BuscadorEmpresas cargar(Path rutaExplicita) throws IOException {
        List<Path> candidatos = new ArrayList<>();
        if (rutaExplicita != null) candidatos.add(rutaExplicita);
        String env = System.getenv("PAGINAS_AMARILLAS_DATOS");
        if (env != null && !env.isBlank()) candidatos.add(Path.of(env));
        String env2 = System.getenv("PAGINAS_ZONAS_DATOS");
        if (env2 != null && !env2.isBlank()) candidatos.add(Path.of(env2));
        candidatos.add(Path.of("data/empresas_publicas_madrid_extremadura_asturias.csv"));
        candidatos.add(Path.of("../data/empresas_publicas_madrid_extremadura_asturias.csv"));
        candidatos.add(Path.of("../../data/empresas_publicas_madrid_extremadura_asturias.csv"));
        candidatos.add(Path.of("empresas_publicas_madrid_extremadura_asturias.csv"));

        for (Path p : candidatos) {
            if (Files.isDirectory(p)) return new BuscadorEmpresas(leerCsvDeCarpeta(p));
            if (Files.isRegularFile(p)) {
                try (InputStream in = Files.newInputStream(p)) { return new BuscadorEmpresas(leerCsv(in)); }
            }
        }
        // Respaldo: carpetas por zona data/<codigo>/<codigo>.csv
        for (Path base : List.of(Path.of("data"), Path.of("../data"), Path.of("../../data"))) {
            if (Files.isDirectory(base)) {
                List<Empresa> todas = leerCsvDeCarpetasPorZona(base);
                if (!todas.isEmpty()) return new BuscadorEmpresas(todas);
            }
        }
        try (InputStream in = BuscadorEmpresas.class.getResourceAsStream("/empresas_publicas_madrid_extremadura_asturias.csv")) {
            if (in != null) return new BuscadorEmpresas(leerCsv(in));
        }
        throw new IOException("No se encuentra empresas_publicas_madrid_extremadura_asturias.csv. "
                + "Copia el CSV junto al programa, usa --datos <ruta> (fichero o carpeta de una zona, p. ej. data/mad) "
                + "o la variable PAGINAS_AMARILLAS_DATOS.");
    }

    /** Lee todos los CSV (ordenados) de una carpeta, sin recursión en subcarpetas de carpetas ya cargadas. */
    static List<Empresa> leerCsvDeCarpeta(Path carpeta) throws IOException {
        List<Empresa> out = new ArrayList<>();
        try (Stream<Path> s = Files.list(carpeta)) {
            for (Path p : s.filter(p -> p.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".csv")).sorted().toList()) {
                try (InputStream in = Files.newInputStream(p)) { out.addAll(leerCsv(in)); }
            }
        }
        return out;
    }

    /** Lee data/&lt;cod&gt;/&lt;cod&gt;.csv de cada subcarpeta de zona, en orden alfabético de código. */
    static List<Empresa> leerCsvDeCarpetasPorZona(Path baseData) throws IOException {
        List<Empresa> out = new ArrayList<>();
        try (Stream<Path> s = Files.list(baseData)) {
            List<Path> subs = s.filter(Files::isDirectory).sorted().toList();
            for (Path sub : subs) {
                String cod = sub.getFileName().toString();
                Path csv = sub.resolve(cod + ".csv");
                if (Files.isRegularFile(csv)) {
                    try (InputStream in = Files.newInputStream(csv)) { out.addAll(leerCsv(in)); }
                }
            }
        }
        return out;
    }

    public static List<Empresa> leerCsv(InputStream in) throws IOException {
        List<Empresa> out = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            String cabecera = br.readLine();
            if (cabecera == null) return out;
            List<String> cols = parsearLineaCsv(cabecera);
            Map<String, Integer> idx = new HashMap<>();
            for (int i = 0; i < cols.size(); i++) idx.put(cols.get(i).trim(), i);

            String linea;
            // El CSV está generado sin saltos dentro de campos entrecomillados complejos,
            // pero se soporta el caso leyendo registro a registro con comillas abiertas.
            StringBuilder registro = new StringBuilder();
            boolean dentroComillas = false;
            while ((linea = br.readLine()) != null) {
                if (registro.length() > 0) registro.append('\n');
                registro.append(linea);
                for (char c : linea.toCharArray()) if (c == '"') dentroComillas = !dentroComillas;
                if (dentroComillas) continue;
                List<String> v = parsearLineaCsv(registro.toString());
                registro.setLength(0);
                if (v.size() < 2 || v.get(0).isBlank()) continue;
                String organismo = campo(v, idx, "organismo_adscripcion");
                if (organismo.isBlank()) organismo = campo(v, idx, "consejeria_adscripcion"); // compat. v1 Madrid
                out.add(new Empresa(
                        parseEntero(campo(v, idx, "id")),
                        campo(v, idx, "codigo_zona"),
                        campo(v, idx, "nombre"), campo(v, idx, "tipo"), campo(v, idx, "ambito"),
                        campo(v, idx, "sector_actividad"), organismo,
                        campo(v, idx, "direccion"), campo(v, idx, "telefono"), campo(v, idx, "email"),
                        campo(v, idx, "web"), campo(v, idx, "persona_referencia"), campo(v, idx, "estado"),
                        campo(v, idx, "fuente_url"), campo(v, idx, "fecha_verificacion")));
            }
        }
        return out;
    }

    private static String campo(List<String> v, Map<String, Integer> idx, String nombre) {
        Integer i = idx.get(nombre);
        return (i == null || i >= v.size()) ? "" : v.get(i);
    }

    private static int parseEntero(String s) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return 0; }
    }

    /** Parser CSV sencillo con soporte de comillas y comillas dobles escapadas. */
    static List<String> parsearLineaCsv(String linea) {
        List<String> campos = new ArrayList<>();
        StringBuilder actual = new StringBuilder();
        boolean dentro = false;
        for (int i = 0; i < linea.length(); i++) {
            char c = linea.charAt(i);
            if (dentro) {
                if (c == '"') {
                    if (i + 1 < linea.length() && linea.charAt(i + 1) == '"') { actual.append('"'); i++; }
                    else dentro = false;
                } else actual.append(c);
            } else if (c == '"' && actual.isEmpty()) {
                dentro = true;
            } else if (c == ',') {
                campos.add(actual.toString()); actual.setLength(0);
            } else actual.append(c);
        }
        campos.add(actual.toString());
        return campos;
    }

    // ---------- Exportación ----------
    public void exportarCsv(Path destino, List<Empresa> filas) throws IOException {
        try (BufferedWriter w = Files.newBufferedWriter(destino, StandardCharsets.UTF_8)) {
            w.write(Empresa.cabeceraCsv()); w.newLine();
            for (Empresa e : filas) { w.write(e.aCsv()); w.newLine(); }
        }
    }

    public void exportarJson(Path destino, List<Empresa> filas) throws IOException {
        StringBuilder sb = new StringBuilder("[\n");
        for (int i = 0; i < filas.size(); i++) {
            Empresa e = filas.get(i);
            sb.append("  {")
              .append("\"id\":").append(e.getId())
              .append(",\"codigo_zona\":\"").append(escJson(e.getCodigoZona())).append("\"")
              .append(",\"nombre\":\"").append(escJson(e.getNombre())).append("\"")
              .append(",\"tipo\":\"").append(escJson(e.getTipo())).append("\"")
              .append(",\"ambito\":\"").append(escJson(e.getAmbito())).append("\"")
              .append(",\"sector_actividad\":\"").append(escJson(e.getSectorActividad())).append("\"")
              .append(",\"organismo_adscripcion\":\"").append(escJson(e.getOrganismoAdscripcion())).append("\"")
              .append(",\"telefono\":\"").append(escJson(e.getTelefono())).append("\"")
              .append(",\"email\":\"").append(escJson(e.getEmail())).append("\"")
              .append(",\"web\":\"").append(escJson(e.getWeb())).append("\"")
              .append(",\"persona_referencia\":\"").append(escJson(e.getPersonaReferencia())).append("\"")
              .append(",\"direccion\":\"").append(escJson(e.getDireccion())).append("\"")
              .append(",\"fuente_url\":\"").append(escJson(e.getFuenteUrl())).append("\"}")
              .append(i + 1 < filas.size() ? ",\n" : "\n");
        }
        sb.append("]\n");
        Files.writeString(destino, sb.toString(), StandardCharsets.UTF_8);
    }

    private static String escJson(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", " ").replace("\r", " ");
    }
}
