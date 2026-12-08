package tecnicos;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;

/** Alta (crear): pide DNI, nombre y teléfono y añade el técnico. */
public class DialogoAlta extends DialogoBase {

    private static final long serialVersionUID = 1L;

    private final JTextField dni;
    private final JTextField nombre;
    private final JTextField telefono;

    public DialogoAlta(JFrame padre, GestorTecnicos gestor) {
        super(padre, gestor, Txt.TIT_ALTA);
        instruccion(Txt.INSTR_ALTA);
        dni = campo(Txt.CAMPO_DNI);
        nombre = campo(Txt.CAMPO_NOMBRE);
        telefono = campo(Txt.CAMPO_TELEFONO);
        JButton aceptar = boton(Txt.BTN_ACEPTAR, e -> aceptar());
        botonCancelar();
        mostrar(aceptar);
    }

    private void aceptar() {
        try {
            Tecnico t = Tecnico.crear(dni.getText(), nombre.getText(), telefono.getText());
            gestor.alta(t);
            Avisos.info(this, I18n.t(Txt.MSG_ALTA_OK, t.getNombre(), t.getDni()));
            dispose();
        } catch (ErrorApp e) {
            Avisos.error(this, e);   // la ventana sigue abierta para corregir el dato
        }
    }
}
