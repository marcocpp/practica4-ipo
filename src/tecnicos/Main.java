package tecnicos;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Locale;
import java.util.Properties;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Punto de entrada. Todos los ficheros externos (idiomas, datos, imágenes y
 * configuración) se buscan en la carpeta donde está el .jar, de modo que se pueden
 * editar sin recompilar. Opcionalmente se puede indicar otra carpeta como argumento.
 */
public final class Main {

    public static final String FICHERO_IDIOMAS = "idiomas.txt";
    public static final String FICHERO_DATOS = "tecnicos.tsv";
    public static final String FICHERO_CONFIG = "config.properties";

    private static Path dirBase;

    private Main() {
    }

    public static Path getDirBase() {
        return dirBase;
    }

    public static void main(String[] args) {
        dirBase = args.length > 0 ? Paths.get(args[0]).toAbsolutePath().normalize() : localizarDirBase();
        SwingUtilities.invokeLater(Main::arrancar);
    }

    private static void arrancar() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // se queda el aspecto por defecto de Swing
        }

        // 1. Idiomas
        Path ficheroIdiomas = dirBase.resolve(FICHERO_IDIOMAS);
        FicheroIdiomas.ErrorFormato errorIdiomas = null;
        try {
            I18n.cargar(ficheroIdiomas, dirBase);
        } catch (FicheroIdiomas.ErrorFormato e) {
            errorIdiomas = e;
        }
        if (!I18n.hayIdiomas()) {
            // Sin ningún idioma no hay textos que mostrar: único mensaje fijo de la aplicación,
            // en los dos idiomas obligatorios.
            JOptionPane.showMessageDialog(null,
                    "No se ha podido cargar ningún idioma del fichero / No language could be loaded from the file:\n"
                    + ficheroIdiomas + "\n\n" + errorIdiomas.getDetalle().getClave() + " "
                    + java.util.Arrays.toString(errorIdiomas.getDetalle().getArgs()),
                    "Error", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
        I18n.setActual(elegirIdioma());
        if (errorIdiomas != null) {
            Avisos.error(null, I18n.t(Txt.ERR_IDIOMAS, ficheroIdiomas,
                    errorIdiomas.getDetalle().getLocalizedMessage()));
        }
        VentanaPrincipal.avisarSiIncompleto(null);

        // 2. Datos
        GestorTecnicos gestor = new GestorTecnicos(dirBase.resolve(FICHERO_DATOS));
        String errorDatos = cargarDatos(gestor);

        // 3. Ventana principal
        VentanaPrincipal v = new VentanaPrincipal(gestor, Main::guardarConfig);
        v.setVisible(true);
        if (errorDatos != null) {
            Avisos.error(v, errorDatos);
        }
    }

    /**
     * Carga el fichero TSV en memoria. Devuelve el mensaje de error (ya traducido) que hay
     * que mostrar, o null si todo ha ido bien.
     */
    static String cargarDatos(GestorTecnicos gestor) {
        try {
            List<String> malas = gestor.cargar();
            if (malas.isEmpty()) {
                return null;
            }
            List<String> muestra = malas.subList(0, Math.min(10, malas.size()));
            return I18n.t(Txt.ERR_DATOS_LINEAS, malas.size(), String.join("\n", muestra)
                    + (malas.size() > muestra.size() ? "\n..." : ""));
        } catch (ErrorApp e) {
            return e.getLocalizedMessage();
        }
    }

    /** Idioma guardado en la configuración; si no, el del sistema; si no, el primero del fichero. */
    private static Idioma elegirIdioma() {
        Properties p = new Properties();
        Path conf = dirBase.resolve(FICHERO_CONFIG);
        if (Files.exists(conf)) {
            try (InputStream in = Files.newInputStream(conf)) {
                p.load(in);
            } catch (IOException e) {
                // configuración ilegible: se ignora
            }
        }
        Idioma i = I18n.buscar(p.getProperty("idioma"));
        if (i == null) {
            i = I18n.buscar(Locale.getDefault().getLanguage());
        }
        return i != null ? i : I18n.getRespaldo();
    }

    static void guardarConfig() {
        Properties p = new Properties();
        p.setProperty("idioma", I18n.getActual().getCodigo());
        try (OutputStream out = Files.newOutputStream(dirBase.resolve(FICHERO_CONFIG))) {
            p.store(out, "Gestion de Tecnicos - ultimo idioma usado");
        } catch (IOException e) {
            System.err.println("No se pudo guardar la configuración: " + e);
        }
    }

    /** Carpeta del .jar (o del directorio de clases); si ahí no está el fichero de idiomas, la carpeta actual. */
    private static Path localizarDirBase() {
        try {
            Path p = Paths.get(Main.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            Path dir = Files.isDirectory(p) ? p : p.getParent();
            for (Path d = dir; d != null; d = d.getParent()) {
                if (Files.exists(d.resolve(FICHERO_IDIOMAS))) {
                    return d;
                }
                if (d.equals(dir.getParent())) {
                    break; // sólo se mira la carpeta del jar y la de encima (p. ej. bin/..)
                }
            }
        } catch (Exception e) {
            // se usa la carpeta actual
        }
        return Paths.get("").toAbsolutePath();
    }
}
