package es.bender.paginasamarillas;

import java.util.*;

/**
 * Catálogo de zonas: cada zona tiene un código de 3 letras (las primeras
 * tres letras de su nombre, sin acentos) y su propio directorio de datos
 * en {@code data/<codigo>/}.
 *
 * <p>Ejemplos: para <b>Mad</b>rid se teclea {@code mad}; para
 * <b>Ext</b>remadura, {@code ext}; para el Principado de <b>Ast</b>urias,
 * {@code ast}.</p>
 *
 * <p>Este catálogo debe coincidir con {@code data/zonas.csv}
 * (lo comprueba {@code tools/clasificar_por_zona.py}).</p>
 */
public final class Zonas {

    private Zonas() { }

    /** Entrada del catálogo: código de 3 letras + nombre de la zona. */
    public record Entrada(String codigo, String nombre) { }

    public static final List<Entrada> CATALOGO = List.of(
            new Entrada("mad", "Comunidad de Madrid"),
            new Entrada("ext", "Extremadura"),
            new Entrada("ast", "Principado de Asturias")
    );

    private static final Map<String, String> POR_CODIGO = new HashMap<>();
    static {
        for (Entrada e : CATALOGO) POR_CODIGO.put(e.codigo(), e.nombre());
    }

    /** Nombre de la zona para un código («mad» → «Comunidad de Madrid»), o «» si no existe. */
    public static String nombreDe(String codigo) {
        if (codigo == null) return "";
        return POR_CODIGO.getOrDefault(codigo.trim().toLowerCase(Locale.ROOT), "");
    }

    /** ¿Es un código de zona conocido (3 letras, p. ej. «mad»)? */
    public static boolean esCodigo(String texto) {
        return texto != null && POR_CODIGO.containsKey(texto.trim().toLowerCase(Locale.ROOT));
    }

    /**
     * Interpreta un texto tecleado por la persona usuaria como zona:
     * <ul>
     *   <li>el código de 3 letras: {@code mad};</li>
     *   <li>la etiqueta de la GUI: {@code mad — Comunidad de Madrid};</li>
     *   <li>el nombre (o su comienzo, sin acentos): {@code madrid}.</li>
     * </ul>
     * Devuelve el código («mad») o {@code ""} si el texto no es una zona.
     * Esto es lo que permite «teclear las iniciales de la zona»:
     * escribir solo {@code mad} en el buscador muestra las entidades de Madrid.
     */
    public static String codigoDeConsulta(String texto) {
        if (texto == null || texto.isBlank()) return "";
        String t = texto.trim();
        String bajo = BuscadorEmpresas.normalizar(t);
        // «mad — Comunidad de Madrid…» (desplegable) o «mad: …»
        String primero = bajo.split("[\\s—:\\-]+")[0];
        if (esCodigo(primero)) return primero;
        if (esCodigo(bajo)) return bajo;
        for (Entrada e : CATALOGO) {
            String nombre = BuscadorEmpresas.normalizar(e.nombre());
            // «madrid» / «asturias» son palabras del nombre («Comunidad de Madrid»…)
            boolean esPalabraDelNombre = Arrays.stream(nombre.split("[, ]"))
                    .anyMatch(bajo::equals);
            if (bajo.equals(nombre) || nombre.startsWith(bajo + " ") || nombre.startsWith(bajo + ",")
                    || esPalabraDelNombre) {
                return e.codigo();
            }
        }
        return "";
    }
}
