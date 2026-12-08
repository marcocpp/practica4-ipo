package tecnicos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Un idioma leído del fichero de idiomas: código, cadenas de texto y rutas de imágenes. */
public class Idioma {

    /** Posición de la imagen de la bandera dentro de la lista de imágenes. */
    public static final int IMG_BANDERA = 0;
    /** Posición de la imagen internacionalizada (portada) dentro de la lista de imágenes. */
    public static final int IMG_PORTADA = 1;

    private final String codigo;
    private final List<String> cadenas;
    private final List<String> imagenes;

    public Idioma(String codigo, List<String> cadenas, List<String> imagenes) {
        this.codigo = codigo;
        this.cadenas = Collections.unmodifiableList(new ArrayList<>(cadenas));
        this.imagenes = Collections.unmodifiableList(new ArrayList<>(imagenes));
    }

    public String getCodigo() {
        return codigo;
    }

    public int numCadenas() {
        return cadenas.size();
    }

    public int numImagenes() {
        return imagenes.size();
    }

    /** Devuelve la cadena i-ésima o null si el idioma no la define. */
    public String cadena(int i) {
        return i < cadenas.size() ? cadenas.get(i) : null;
    }

    /** Devuelve la ruta de la imagen i-ésima o null si el idioma no la define. */
    public String imagen(int i) {
        return i < imagenes.size() ? imagenes.get(i) : null;
    }

    /** Nombre del idioma en el propio idioma (primera cadena del bloque), o su código. */
    public String getNombre() {
        String n = cadena(Txt.NOMBRE_IDIOMA.ordinal());
        return (n == null || n.trim().isEmpty()) ? codigo : n.trim();
    }

    @Override
    public String toString() {
        return getNombre() + " (" + codigo + ")";
    }
}
