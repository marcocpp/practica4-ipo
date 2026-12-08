package tecnicos;

import java.awt.Component;

import javax.swing.Icon;
import javax.swing.JOptionPane;

/**
 * Ventanas emergentes de error, información y confirmación.
 * <p>
 * Se usa siempre {@link JOptionPane#showOptionDialog} pasando los botones como texto
 * traducido, para que título, mensaje y botones salgan del fichero de idiomas y no de
 * los textos que trae Swing de serie.
 */
public final class Avisos {

    private Avisos() {
    }

    public static void error(Component padre, ErrorApp e) {
        error(padre, e.getLocalizedMessage());
    }

    public static void error(Component padre, String mensaje) {
        mostrar(padre, mensaje, I18n.t(Txt.TIT_ERROR), JOptionPane.ERROR_MESSAGE, null);
    }

    public static void aviso(Component padre, String mensaje) {
        mostrar(padre, mensaje, I18n.t(Txt.TIT_AVISO), JOptionPane.WARNING_MESSAGE, null);
    }

    public static void info(Component padre, String mensaje) {
        mostrar(padre, mensaje, I18n.t(Txt.TIT_INFO), JOptionPane.INFORMATION_MESSAGE, null);
    }

    public static void info(Component padre, String titulo, String mensaje, Icon icono) {
        mostrar(padre, mensaje, titulo, JOptionPane.INFORMATION_MESSAGE, icono);
    }

    /** Pregunta Sí/No. El botón por defecto es "No" para evitar borrados accidentales. */
    public static boolean confirmar(Component padre, String mensaje) {
        String si = I18n.t(Txt.BTN_SI);
        String no = I18n.t(Txt.BTN_NO);
        int r = JOptionPane.showOptionDialog(padre, html(mensaje), I18n.t(Txt.TIT_CONFIRMAR),
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null,
                new Object[] {si, no}, no);
        return r == 0;
    }

    private static void mostrar(Component padre, String mensaje, String titulo, int tipo, Icon icono) {
        String ok = I18n.t(Txt.BTN_ACEPTAR);
        JOptionPane.showOptionDialog(padre, html(mensaje), titulo, JOptionPane.DEFAULT_OPTION, tipo,
                icono, new Object[] {ok}, ok);
    }

    /** Convierte el texto a HTML con ancho máximo para que los mensajes largos se partan en líneas. */
    private static String html(String s) {
        String e = s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\n", "<br>");
        int ancho = s.length() > 60 ? 380 : 0;
        return ancho > 0 ? "<html><body style='width:" + ancho + "px'>" + e + "</body></html>"
                : "<html>" + e + "</html>";
    }
}
