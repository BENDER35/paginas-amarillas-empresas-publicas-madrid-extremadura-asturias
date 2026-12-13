package es.bender.paginasamarillas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.List;

/**
 * Páginas Amarillas de las Empresas Públicas de Madrid, Extremadura y Asturias — versión Java (Linux).
 *
 * Sin argumentos abre la ventana gráfica (Swing). Con opciones trabaja en
 * consola, p. ej.:
 *   java -jar paginas.jar --zona mad --detalle     (zona de Madrid: teclea «mad»)
 *   java -jar paginas.jar --buscar "metro transporte"
 *   java -jar paginas.jar --listar --tipo "Fundación"
 *   java -jar paginas.jar --persona "Jorge Rodrigo"
 *   java -jar paginas.jar --buscar canal --exportar resultados.csv
 *   java -jar paginas.jar --self-test
 */
public class PaginasAmarillasApp {

    public static void main(String[] args) {
        Opciones op = Opciones.parsear(args);
        if (op.ayuda) { System.out.println(AYUDA); return; }

        Idiomas t = new Idiomas(op.idioma);
        BuscadorEmpresas buscador;
        try {
            buscador = BuscadorEmpresas.cargar(op.datos);
        } catch (IOException ex) {
            System.err.println("ERROR: " + ex.getMessage());
            System.exit(2); return;
        }

        if (op.selfTest) { System.exit(pruebaAutomatica(buscador) ? 0 : 1); return; }

        boolean modoConsola = op.cli || op.buscar != null || op.listar || op.persona != null
                || op.zona != null || op.zonas || op.exportar != null || GraphicsEnvironment.isHeadless();

        if (op.zonas) {
            System.out.println(t.get("zonas") + ":");
            for (Zonas.Entrada e : Zonas.CATALOGO) {
                System.out.printf("  %s  %s (%d)%n", e.codigo(), e.nombre(), buscador.buscarPorZona(e.codigo()).size());
            }
            return;
        }

        if (!modoConsola) {
            SwingUtilities.invokeLater(() -> new VentanaPrincipal(buscador, t, op).setVisible(true));
            return;
        }

        if (op.buscar != null || op.listar || op.persona != null || op.zona != null) {
            List<Empresa> r = aplicarFiltros(buscador, op);
            imprimir(buscador, r, t, op.detalle);
            if (op.exportar != null) exportar(buscador, r, op.exportar);
            return;
        }
        if (op.exportar != null) { exportar(buscador, buscador.todas(), op.exportar); return; }

        // Consola interactiva
        System.out.println("== " + t.get("titulo") + " ==");
        System.out.println(buscador.total() + " " + t.get("cargadas"));
        System.out.println(t.get("comandos"));
        Scanner sc = new Scanner(System.in, "UTF-8");
        while (true) {
            System.out.print(t.get("prompt"));
            if (!sc.hasNextLine()) break;
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;
            String bajo = BuscadorEmpresas.normalizar(linea);
            if (bajo.equals(t.get("salir")) || bajo.equals("salir") || bajo.equals("exit") || bajo.equals("quit")) break;
            if (bajo.equals(t.get("ayuda")) || bajo.equals("ayuda") || bajo.equals("help")) {
                System.out.println(AYUDA); continue;
            }
            if (bajo.equals("listar") || bajo.equals("listar todas") || bajo.equals("list")) {
                imprimir(buscador, buscador.todas(), t, false); continue;
            }
            if (bajo.equals("zonas") || bajo.equals("zones") || bajo.equals("zonak")) {
                for (Zonas.Entrada e : Zonas.CATALOGO) {
                    System.out.printf("  %s  %s (%d)%n", e.codigo(), e.nombre(), buscador.buscarPorZona(e.codigo()).size());
                }
                continue;
            }
            if (bajo.startsWith("zona ") || bajo.startsWith("zona:")) {
                imprimir(buscador, buscador.buscarPorZona(linea.substring(5).trim()), t, false); continue;
            }
            String texto = linea;
            for (String prefijo : new String[]{"buscar ", "search ", "bilatu ", "buscar:"}) {
                if (bajo.startsWith(BuscadorEmpresas.normalizar(prefijo))) { texto = linea.substring(prefijo.length()).trim(); break; }
            }
            imprimir(buscador, buscador.buscar(texto), t, false); // «mad» a secas = zona de Madrid
        }
    }

    static List<Empresa> aplicarFiltros(BuscadorEmpresas b, Opciones op) {
        List<Empresa> r;
        if (op.persona != null) r = b.buscarPorPersona(op.persona);
        else if (op.zona != null) r = b.buscarPorZona(op.zona);
        else if (op.buscar != null) r = b.buscar(op.buscar); // incluye «mad» = zona
        else r = b.todas();
        return b.filtrar(r, op.tipo, op.ambito, op.zonaCodigo());
    }

    static void imprimir(BuscadorEmpresas b, List<Empresa> r, Idiomas t, boolean detalle) {
        if (r.isEmpty()) { System.out.println(t.get("sin_resultados")); return; }
        System.out.println(r.size() + " " + t.get("resultados") + ":");
        for (Empresa e : r) {
            String tel = e.getTelefono().isBlank() ? "-" : e.getTelefono();
            System.out.printf("  %3d. %-58s | %-3s | %-30s | %s%n", e.getId(), recortar(e.getNombre(), 58), e.getCodigoZona(), recortar(e.getTipo(), 30), tel);
            if (detalle) System.out.println(indentar(e.ficha(t)));
        }
    }

    private static String recortar(String s, int n) { return s.length() > n ? s.substring(0, n - 1) + "…" : s; }
    private static String indentar(String s) { return s.replace("\n", "\n      "); }

    static void exportar(BuscadorEmpresas b, List<Empresa> filas, String destino) {
        try {
            Path p = Path.of(destino);
            if (destino.toLowerCase(Locale.ROOT).endsWith(".json")) b.exportarJson(p, filas);
            else b.exportarCsv(p, filas);
            System.out.println("Exportado: " + p.toAbsolutePath() + " (" + filas.size() + " filas)");
        } catch (IOException ex) {
            System.err.println("ERROR al exportar: " + ex.getMessage()); System.exit(2);
        }
    }

    /** Pruebas automáticas: devuelven true si todo pasa. Se ejecutan con --self-test. */
    static boolean pruebaAutomatica(BuscadorEmpresas b) {
        boolean ok = true;
        ok &= comprobar("carga >= 180 entidades", b.total() >= 180, "total=" + b.total());
        ok &= comprobar("zona 'mad' (Madrid) contiene Metro de Madrid",
                b.buscarPorZona("mad").stream().anyMatch(e -> e.getNombre().contains("Metro de Madrid")), "mad=" + b.buscarPorZona("mad").size());
        ok &= comprobar("buscar 'mad' a secas = zona de Madrid", b.buscar("mad").equals(b.buscarPorZona("mad")), "");
        ok &= comprobar("zona 'ext' contiene Universidad de Extremadura y GPEX",
                b.buscarPorZona("ext").stream().anyMatch(e -> e.getNombre().contains("Universidad de Extremadura"))
                && b.buscarPorZona("ext").stream().anyMatch(e -> e.getNombre().contains("GPEX")), "");
        ok &= comprobar("zona 'ast' contiene SESPA y Universidad de Oviedo",
                b.buscarPorZona("ast").stream().anyMatch(e -> e.getNombre().contains("SESPA"))
                && b.buscarPorZona("ast").stream().anyMatch(e -> e.getNombre().contains("Universidad de Oviedo")), "");
        ok &= comprobar("buscar 'ext' a secas = zona de Extremadura", b.buscar("ext").equals(b.buscarPorZona("ext")), "");
        ok &= comprobar("las 3 zonas del catálogo tienen entidades",
                Zonas.CATALOGO.stream().allMatch(e -> !b.buscarPorZona(e.codigo()).isEmpty()), "zonas=" + b.zonas().size());
        ok &= comprobar("buscar 'metro' encuentra Metro de Madrid",
                b.buscar("metro").stream().anyMatch(e -> e.getNombre().contains("Metro de Madrid")), "");
        ok &= comprobar("buscar sin acentos 'television' encuentra Radio Televisión Madrid",
                b.buscar("television").stream().anyMatch(e -> e.getNombre().contains("Radio Televisión")), "");
        ok &= comprobar("buscar 'canal agua' (multi-palabra)",
                b.buscar("canal agua").stream().anyMatch(e -> e.getNombre().contains("Canal de Isabel")), "");
        ok &= comprobar("buscar por persona 'Jorge Rodrigo'",
                b.buscarPorPersona("Jorge Rodrigo").size() >= 1, "");
        ok &= comprobar("filtro tipo=Fundación > 10",
                b.filtrar(b.todas(), "Fundación", "").size() > 10, "");
        ok &= comprobar("al menos 40 con teléfono", b.todas().stream().filter(e -> !e.getTelefono().isBlank()).count() >= 40, "");
        try {
            Path tmpCsv = Files.createTempFile("paginas-prueba", ".csv");
            Path tmpJson = Files.createTempFile("paginas-prueba", ".json");
            b.exportarCsv(tmpCsv, b.buscar("metro"));
            b.exportarJson(tmpJson, b.buscarPorZona("mad"));
            boolean csvZona = Files.readString(tmpCsv).contains("codigo_zona");
            boolean jsonZona = Files.readString(tmpJson).contains("\"codigo_zona\":\"mad\"");
            ok &= comprobar("exportar CSV/JSON con código de zona", csvZona && jsonZona, "");
            Files.deleteIfExists(tmpCsv); Files.deleteIfExists(tmpJson);
            ok &= comprobar("idiomas es/en/eu/ast cargan",
                    new Idiomas("eu").get("buscar").contains("Bilatu") && new Idiomas("ast").get("titulo").contains("Páxines"), "");
        } catch (IOException ex) {
            ok &= comprobar("exportar sin excepción", false, ex.getMessage());
        }
        System.out.println(ok ? "SELF-TEST: OK ✅" : "SELF-TEST: FALLO ❌");
        return ok;
    }


    private static boolean comprobar(String nombre, boolean condicion, String detalle) {
        System.out.println((condicion ? "  ✓ " : "  ✗ FALLO ") + nombre + (detalle.isBlank() ? "" : "  [" + detalle + "]"));
        return condicion;
    }

    static final String AYUDA = """
            Páginas Amarillas de las Empresas Públicas de Madrid, Extremadura y Asturias (Java)

            Uso sin opciones: abre la ventana gráfica (si hay pantalla).
            En el buscador puedes teclear el código de 3 letras de una zona
            (p. ej. mad = Madrid, ext = Extremadura, ast = Asturias).

              --cli                 consola interactiva (vale teclear: mad, zona mad, zonas)
              --zona <cod|nombre> filtra por zona: mad, ext, ast (o el nombre completo)
              --zonas             lista las zonas y cuántas entidades tiene cada una
              --buscar <texto>    busca en todos los campos (admite varias palabras;
                                  si es un código de zona, p. ej. mad, filtra por esa zona)
              --listar              lista todas las entidades
              --persona <texto>     busca en «persona de referencia»
              --buscar <texto> --detalle   muestra la ficha completa de cada resultado
              --tipo <tipo>         filtra por tipo (ver --listar y gira en la GUI)
              --ambito <ámbito>     filtra por ámbito (Comunidad de Madrid, Extremadura, Principado de Asturias…)
              --idioma es|en|eu|ast idioma de la interfaz (español, inglés, euskera, asturiano/bable)
              --datos <ruta.csv>    usa otro fichero de datos (o una carpeta de zona, p. ej. data/mad)
              --exportar <fichero>  exporta los resultados (.csv o .json) con su código de zona
              --self-test           ejecuta las pruebas automáticas
              --ayuda               esta ayuda

            Ejemplos:
              java -jar paginas.jar --zona mad --detalle
              java -jar paginas.jar --buscar ext
              java -jar paginas.jar --buscar "canal agua"
              java -jar paginas.jar --listar --tipo "Fundación" --idioma eu
              java -jar paginas.jar --persona "Jorge Rodrigo" --exportar altas.csv
            """;

    // ---------- Opciones ----------
    static class Opciones {
        String buscar, persona, tipo, ambito, idioma = "es", exportar, zona;
        Path datos;
        boolean ayuda, listar, detalle, cli, selfTest, gui, zonas;

        /** Código de zona normalizado para filtrar ("" = sin filtro de zona). */
        String zonaCodigo() {
            if (zona != null && !zona.isBlank()) return Zonas.codigoDeConsulta(zona);
            if (buscar != null && Zonas.esCodigo(BuscadorEmpresas.normalizar(buscar))) return Zonas.codigoDeConsulta(buscar);
            return "";
        }

        static Opciones parsear(String[] args) {
            Opciones o = new Opciones();
            int[] pos = {0};
            java.util.function.Supplier<String> valor = () -> pos[0] + 1 < args.length ? args[++pos[0]] : "";
            for (; pos[0] < args.length; pos[0]++) {
                String a = args[pos[0]];
                switch (a) {
                    case "--ayuda", "--help", "-h" -> o.ayuda = true;
                    case "--buscar", "-b" -> o.buscar = valor.get();
                    case "--persona" -> o.persona = valor.get();
                    case "--zona" -> o.zona = valor.get();
                    case "--zonas" -> o.zonas = true;
                    case "--tipo" -> o.tipo = valor.get();
                    case "--ambito" -> o.ambito = valor.get();
                    case "--idioma", "--lang" -> o.idioma = valor.get();
                    case "--datos" -> o.datos = Path.of(valor.get());
                    case "--exportar" -> o.exportar = valor.get();
                    case "--listar", "-l" -> o.listar = true;
                    case "--detalle", "-d" -> o.detalle = true;
                    case "--cli" -> o.cli = true;
                    case "--gui" -> o.gui = true;
                    case "--self-test" -> o.selfTest = true;
                    default -> {
                        if (a.startsWith("--buscar=")) o.buscar = a.substring(9);
                        else if (a.startsWith("--persona=")) o.persona = a.substring(10);
                        else if (a.startsWith("--zona=")) o.zona = a.substring(7);
                        else if (a.startsWith("--tipo=")) o.tipo = a.substring(7);
                        else if (a.startsWith("--ambito=")) o.ambito = a.substring(9);
                        else if (a.startsWith("--idioma=")) o.idioma = a.substring(9);
                        else if (a.startsWith("--lang=")) o.idioma = a.substring(7);
                        else if (a.startsWith("--datos=")) o.datos = Path.of(a.substring(8));
                        else if (a.startsWith("--exportar=")) o.exportar = a.substring(11);
                        else if (!a.startsWith("-")) o.buscar = a; // término suelto = búsqueda
                        else { System.err.println("Opción desconocida: " + a + " (usa --ayuda)"); }
                    }
                }
            }
            return o;
        }
    }

    // ---------- GUI Swing (Linux) ----------
    static class VentanaPrincipal extends JFrame {
        private final BuscadorEmpresas buscador;
        private Idiomas t;
        private final JTextField campoBuscar = new JTextField(28);
        private final JComboBox<String> comboZona = new JComboBox<>();
        private final JComboBox<String> comboTipo = new JComboBox<>();
        private final JComboBox<String> comboAmbito = new JComboBox<>();
        private final JComboBox<String> comboIdioma = new JComboBox<>();
        private final DefaultListModel<Empresa> modelo = new DefaultListModel<>();
        private final JList<Empresa> lista = new JList<>(modelo);
        private final JTextArea detalle = new JTextArea(18, 52);
        private final JLabel estado = new JLabel();

        VentanaPrincipal(BuscadorEmpresas buscador, Idiomas t, Opciones op) {
            super(t.get("titulo"));
            this.buscador = buscador; this.t = t;
            comboIdioma.setSelectedItem(Idiomas.nombreVisible(t.codigo()));

            JPanel sup = new JPanel(new FlowLayout(FlowLayout.LEFT));
            campoBuscar.setToolTipText(t.get("buscar"));
            JButton btnBuscar = new JButton("🔎");
            JButton btnListar = new JButton(t.get("listar"));
            JButton btnExportar = new JButton(t.get("exportar"));
            JLabel zonaLbl = new JLabel(t.get("zonas") + ":");
            sup.add(new JLabel(t.get("buscar") + ":")); sup.add(campoBuscar); sup.add(btnBuscar);
            sup.add(zonaLbl); sup.add(comboZona);
            sup.add(new JLabel(t.get("tipo") + ":")); sup.add(comboTipo);
            sup.add(new JLabel(t.get("ambito") + ":")); sup.add(comboAmbito);
            sup.add(new JLabel(t.get("idioma") + ":")); sup.add(comboIdioma);
            sup.add(btnListar); sup.add(btnExportar);

            detalle.setEditable(false); detalle.setLineWrap(true);
            detalle.setText(t.get("escribe_busqueda") + "\n\n" + t.get("titulo") + "\n" + buscador.total() + " " + t.get("cargadas"));

            JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(lista), new JScrollPane(detalle));
            split.setDividerLocation(260);
            add(sup, BorderLayout.NORTH); add(split, BorderLayout.CENTER); add(estado, BorderLayout.SOUTH);

            rellenarCombos();
            ActionListener refrescar = ev -> refrescar();
            btnBuscar.addActionListener(refrescar);
            btnListar.addActionListener(ev -> { campoBuscar.setText(""); comboZona.setSelectedIndex(0); refrescar(); });
            campoBuscar.addActionListener(refrescar);
            comboZona.addActionListener(refrescar);
            comboTipo.addActionListener(refrescar); comboAmbito.addActionListener(refrescar);
            comboIdioma.addActionListener(ev -> {
                String cod = switch (String.valueOf(comboIdioma.getSelectedItem())) {
                    case "English" -> "en"; case "Euskara" -> "eu"; case "Asturianu (bable)" -> "ast"; default -> "es";
                };
                VentanaPrincipal.this.t = new Idiomas(cod); setTitle(VentanaPrincipal.this.t.get("titulo")); zonaLbl.setText(VentanaPrincipal.this.t.get("zonas") + ":"); rellenarCombos(); refrescar();
                detalle.setText(VentanaPrincipal.this.t.get("escribe_busqueda"));
            });
            btnExportar.addActionListener(ev -> {
                JFileChooser fc = new JFileChooser();
                if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                    List<Empresa> actuales = new java.util.ArrayList<>();
                    modelo.elements().asIterator().forEachRemaining(actuales::add);
                    exportar(buscador, actuales, fc.getSelectedFile().getAbsolutePath());
                }
            });
            lista.addListSelectionListener(ev -> {
                Empresa sel = lista.getSelectedValue();
                if (sel != null) detalle.setText(sel.ficha(t));
            });

            setSize(980, 680); setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);
            refrescar();
        }

        private void rellenarCombos() {
            comboZona.removeAllItems(); comboTipo.removeAllItems(); comboAmbito.removeAllItems(); comboIdioma.removeAllItems();
            comboZona.addItem(t.get("todas_zonas"));
            buscador.zonas().forEach(c -> comboZona.addItem(c + " — " + Zonas.nombreDe(c)));
            comboTipo.addItem(t.get("todos_tipos")); buscador.tipos().forEach(comboTipo::addItem);
            comboAmbito.addItem(t.get("todos_ambitos")); buscador.ambitos().forEach(comboAmbito::addItem);
            Idiomas.CODIGOS.forEach(c -> comboIdioma.addItem(Idiomas.nombreVisible(c)));
            comboIdioma.setSelectedItem(Idiomas.nombreVisible(t.codigo()));
        }

        private void refrescar() {
            // Teclear solo el código («mad») en el buscador también filtra por zona.
            List<Empresa> r = buscador.buscar(campoBuscar.getText());
            String tipo = String.valueOf(comboTipo.getSelectedItem());
            String ambito = String.valueOf(comboAmbito.getSelectedItem());
            String zona = String.valueOf(comboZona.getSelectedItem());
            if (tipo.equals(t.get("todos_tipos"))) tipo = "";
            if (ambito.equals(t.get("todos_ambitos"))) ambito = "";
            if (zona.equals(t.get("todas_zonas"))) zona = "";
            r = buscador.filtrar(r, tipo, ambito, zona);
            modelo.clear(); r.forEach(modelo::addElement);
            estado.setText(r.size() + " " + t.get("resultados"));
            if (r.isEmpty()) detalle.setText(t.get("sin_resultados"));
        }
    }
}
