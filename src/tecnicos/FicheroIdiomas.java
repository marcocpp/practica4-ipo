package tecnicos;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Lector del fichero de idiomas con el formato del enunciado:
 *
 * <pre>
 * &lt;número de idiomas&gt;
 * &lt;código de idioma de 2 letras&gt;
 * &lt;número de cadenas&gt;
 * &lt;cadena 1&gt; ... &lt;cadena N&gt;
 * &lt;número de imágenes&gt;
 * &lt;ruta 1&gt; ... &lt;ruta M&gt;
 * &lt;código del idioma 2&gt; ...
 * </pre>
 *
 * El fichero se codifica en UTF-8. Dentro de una cadena, la secuencia {@code \n}
 * representa un salto de línea y {@code {0}, {1}...} los datos variables.
 * <p>
 * La lectura es tolerante: se leen bloques de idioma hasta el final del fichero, de
 * modo que si alguien añade o quita un idioma y olvida actualizar el número de la
 * primera línea, la aplicación sigue funcionando.
 */
public final class FicheroIdiomas {

    /** Error de formato. Conserva los idiomas leídos correctamente antes del error. */
    public static class ErrorFormato extends Exception {
        private static final long serialVersionUID = 1L;
        private final ErrorApp detalle;
        private final List<Idioma> leidos;

        ErrorFormato(ErrorApp detalle, List<Idioma> leidos) {
            super(detalle.getClave().name());
            this.detalle = detalle;
            this.leidos = leidos;
        }

        public ErrorApp getDetalle() {
            return detalle;
        }

        public List<Idioma> getLeidos() {
            return leidos;
        }
    }

    private final List<String> lineas;
    private int pos;            // índice de la siguiente línea a leer
    private final List<Idioma> idiomas = new ArrayList<>();

    private FicheroIdiomas(List<String> lineas) {
        this.lineas = lineas;
    }

    public static List<Idioma> leer(Path fichero) throws ErrorFormato {
        List<String> lineas;
        try {
            lineas = Files.readAllLines(fichero, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new ErrorFormato(new ErrorApp(Txt.ERR_IDIOMAS_NO_EXISTE, e.getMessage()),
                    new ArrayList<Idioma>());
        }
        if (!lineas.isEmpty() && lineas.get(0).startsWith("﻿")) {
            lineas.set(0, lineas.get(0).substring(1)); // BOM de algunos editores de Windows
        }
        return new FicheroIdiomas(lineas).parsear();
    }

    private List<Idioma> parsear() throws ErrorFormato {
        saltarVacias();
        int declarados = leerNumero();
        saltarVacias();
        while (pos < lineas.size()) {
            int lineaCodigo = pos + 1;
            String codigo = lineas.get(pos++).trim().toLowerCase();
            if (!codigo.matches("[a-z]{2}")) {
                error(new ErrorApp(Txt.ERR_IDIOMAS_CODIGO, lineaCodigo, codigo));
            }
            for (Idioma i : idiomas) {
                if (i.getCodigo().equals(codigo)) {
                    error(new ErrorApp(Txt.ERR_IDIOMAS_DUPLICADO, lineaCodigo, codigo));
                }
            }
            List<String> cadenas = leerBloque(codigo, false);
            List<String> imagenes = leerBloque(codigo, true);
            idiomas.add(new Idioma(codigo, cadenas, imagenes));
            saltarVacias();
        }
        if (idiomas.isEmpty()) {
            error(new ErrorApp(Txt.ERR_IDIOMAS_VACIO));
        }
        if (declarados != idiomas.size()) {
            System.err.println("Aviso: el fichero de idiomas declara " + declarados
                    + " idiomas pero contiene " + idiomas.size());
        }
        return idiomas;
    }

    /** Lee "número" + tantas líneas como indique ese número. */
    private List<String> leerBloque(String codigo, boolean recortar) throws ErrorFormato {
        if (pos >= lineas.size()) {
            error(new ErrorApp(Txt.ERR_IDIOMAS_FIN, pos + 1, codigo));
        }
        int n = leerNumero();
        List<String> res = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            if (pos >= lineas.size()) {
                error(new ErrorApp(Txt.ERR_IDIOMAS_FIN, pos + 1, codigo));
            }
            String s = quitarRetorno(lineas.get(pos++));
            res.add(recortar ? s.trim() : s);
        }
        return res;
    }

    private int leerNumero() throws ErrorFormato {
        if (pos >= lineas.size()) {
            error(new ErrorApp(Txt.ERR_IDIOMAS_VACIO));
        }
        String s = lineas.get(pos).trim();
        try {
            int n = Integer.parseInt(s);
            if (n < 0) {
                throw new NumberFormatException();
            }
            pos++;
            return n;
        } catch (NumberFormatException e) {
            error(new ErrorApp(Txt.ERR_IDIOMAS_NUMERO, pos + 1, s));
            return -1; // inalcanzable
        }
    }

    private void saltarVacias() {
        while (pos < lineas.size() && lineas.get(pos).trim().isEmpty()) {
            pos++;
        }
    }

    private static String quitarRetorno(String s) {
        return s.endsWith("\r") ? s.substring(0, s.length() - 1) : s;
    }

    private void error(ErrorApp e) throws ErrorFormato {
        throw new ErrorFormato(e, new ArrayList<>(idiomas));
    }
}
