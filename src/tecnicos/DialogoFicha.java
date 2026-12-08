package tecnicos;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;

/** Muestra (sólo lectura) los datos de un técnico encontrado en la consulta. */
public class DialogoFicha extends DialogoBase {

    private static final long serialVersionUID = 1L;

    public DialogoFicha(JFrame padre, GestorTecnicos gestor, Tecnico t) {
        super(padre, gestor, Txt.TIT_FICHA);
        soloLectura(campo(Txt.CAMPO_DNI), t.getDni());
        soloLectura(campo(Txt.CAMPO_NOMBRE), t.getNombre());
        soloLectura(campo(Txt.CAMPO_TELEFONO), t.getTelefono());
        JButton cerrar = boton(Txt.BTN_CERRAR, e -> dispose());
        mostrar(cerrar);
    }

    private static void soloLectura(JTextField f, String valor) {
        f.setText(valor);
        f.setEditable(false);
        f.setCaretPosition(0);
    }
}
