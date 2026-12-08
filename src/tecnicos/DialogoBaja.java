package tecnicos;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;

/** Baja (eliminar): pide el DNI, pide confirmación y elimina el técnico. */
public class DialogoBaja extends DialogoBase {

    private static final long serialVersionUID = 1L;

    private final JTextField dni;

    public DialogoBaja(JFrame padre, GestorTecnicos gestor) {
        super(padre, gestor, Txt.TIT_BAJA);
        instruccion(Txt.INSTR_BAJA);
        dni = campo(Txt.CAMPO_DNI);
        JButton eliminar = boton(Txt.BTN_ELIMINAR, e -> eliminar());
        botonCancelar();
        mostrar(eliminar);
    }

    private void eliminar() {
        try {
            Tecnico t = gestor.consulta(dni.getText());
            if (!Avisos.confirmar(this, I18n.t(Txt.MSG_CONFIRMAR_BAJA, t.getNombre(), t.getDni()))) {
                return;
            }
            gestor.baja(t.getDni());
            Avisos.info(this, I18n.t(Txt.MSG_BAJA_OK, t.getNombre(), t.getDni()));
            dispose();
        } catch (ErrorApp e) {
            Avisos.error(this, e);
        }
    }
}
