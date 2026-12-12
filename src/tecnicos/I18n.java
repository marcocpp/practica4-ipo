package tecnicos;

import java.awt.Image;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

import javax.swing.ImageIcon;
import javax.swing.JComponent;

/**
 * Gestor de internacionalización: guarda los idiomas leídos del fichero externo y el
 * idioma activo, y traduce las claves {@link Txt} a texto.
 * <p>
 * Si el idioma activo no define una cadena (tiene menos cadenas de las necesarias) se
 * usa la del primer idioma del fichero (idioma de respaldo).
 */
public final class I18n {

    private static List<Idioma> idiomas = new ArrayList<>();
    private static Idioma actual;
    private static Path ficheroIdiomas;
    private static Path dirBase;

    private I18n() {
    }

    /** Lee el fichero de idiomas. Sólo sustituye la lista si se ha leído algún idioma. */
    public static void cargar(Path fichero, Path base) throws FicheroIdiomas.ErrorFormato {
        ficheroIdiomas = fichero;
        dirBase = base;
        try {
            establecer(FicheroIdiomas.leer(fichero));
        } catch (FicheroIdiomas.ErrorFormato e) {
            if (!e.getLeidos().isEmpty()) {
                establecer(e.getLeidos());
            }
            throw e;
        }
    }

    private static void establecer(List<Idioma> nuevos) {
        String codigoActual = actual == null ? null : actual.getCodigo();
        idiomas = new ArrayList<>(nuevos);
        actual = buscar(codigoActual);   // null si el idioma activo ha desaparecido
    }

    public static boolean hayIdiomas() {
        return !idiomas.isEmpty();
    }

    public static List<Idioma> getIdiomas() {
        return Collections.unmodifiableList(idiomas);
    }

    public static Idioma getActual() {
        return actual;
    }

    public static Idioma getRespaldo() {
        return idiomas.isEmpty() ? null : idiomas.get(0);
    }

    public static Path getFicheroIdiomas() {
        return ficheroIdiomas;
    }

    public static Idioma buscar(String codigo) {
        if (codigo != null) {
            for (Idioma i : idiomas) {
                if (i.getCodigo().equalsIgnoreCase(codigo)) {
                    return i;
                }
            }
        }
        return null;
    }

    /** Activa un idioma. También ajusta el Locale por defecto de Java y Swing. */
    public static void setActual(Idioma idioma) {
        actual = idioma;
        Locale loc = Locale.forLanguageTag(idioma.getCodigo());
        Locale.setDefault(loc);
        JComponent.setDefaultLocale(loc);
    }

    /** ¿Le faltan cadenas al idioma activo? */
    public static boolean actualIncompleto() {
        return actual != null && actual.numCadenas() < Txt.values().length;
    }

    /**
     * Texto de una clave en el idioma activo, sustituyendo {0}, {1}... por los argumentos
     * y la secuencia \n por un salto de línea. (No se usa MessageFormat a propósito: los
     * apóstrofos de idiomas como el francés o el inglés romperían el formato.)
     */
    public static String t(Txt clave, Object... args) {
        int i = clave.ordinal();
        String s = actual == null ? null : actual.cadena(i);
        if (s == null && getRespaldo() != null) {
            s = getRespaldo().cadena(i);
        }
        if (s == null) {
            s = "<" + clave.name() + ">";
        }
        s = s.replace("\\n", "\n");
        for (int a = 0; a < args.length; a++) {
            s = s.replace("{" + a + "}", String.valueOf(args[a]));
        }
        return s;
    }

    /** Ruta de una imagen del idioma activo (o del de respaldo), resuelta respecto al directorio base. */
    public static Path rutaImagen(Idioma idioma, int indice) {
        String r = idioma == null ? null : idioma.imagen(indice);
        if (r == null && getRespaldo() != null) {
            r = getRespaldo().imagen(indice);
        }
        if (r == null) {
            return null;
        }
        Path p = Paths.get(r);
        return p.isAbsolute() ? p : dirBase.resolve(p).normalize();
    }

    /**
     * Carga una imagen del idioma indicado. Si alto &gt; 0 se escala a esa altura.
     * Lanza ErrorApp si el fichero no existe.
     */
    public static ImageIcon imagen(Idioma idioma, int indice, int alto) throws ErrorApp {
        Path p = rutaImagen(idioma, indice);
        if (p == null || !Files.isRegularFile(p)) {
            throw new ErrorApp(Txt.ERR_IMAGEN, p == null ? "?" : p.toString());
        }
        ImageIcon icono = new ImageIcon(p.toString());
        if (icono.getIconWidth() <= 0) {
            throw new ErrorApp(Txt.ERR_IMAGEN, p.toString());
        }
        if (alto > 0 && icono.getIconHeight() != alto) {
            int ancho = Math.max(1, icono.getIconWidth() * alto / icono.getIconHeight());
            icono = new ImageIcon(icono.getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH));
        }
        return icono;
    }

    /** Lista "Español, English, ..." de los idiomas disponibles. */
    public static String nombresIdiomas() {
        StringBuilder sb = new StringBuilder();
        for (Idioma i : idiomas) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(i.getNombre());
        }
        return sb.toString();
    }
}
