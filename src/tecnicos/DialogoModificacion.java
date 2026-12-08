package tecnicos;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;

/**
 * Modificación (actualizar): primero se busca el técnico por DNI y después se pueden
 * cambiar sus tres campos (incluido el DNI, comprobando que no se repita).
 */
public class DialogoModificacion extends DialogoBase {

    private static final long serialVersionUID = 1L;

    private final JTextField buscarDni;
    private final JButton buscar;
    private final JTextField dni;
    private final JTextField nombre;
    private final JTextField telefono;
    private final JButton guardar;
    private Tecnico original;

    public DialogoModificacion(JFrame padre, GestorTecnicos gestor) {
        super(padre, gestor, Txt.TIT_MODIFICACION);
        instruccion(Txt.INSTR_MODIFICACION);
        buscar = new JButton(I18n.t(Txt.BTN_BUSCAR));
        buscar.addActionListener(e -> buscar());
        buscarDni = campo(Txt.CAMPO_DNI, buscar);
        instruccion(Txt.INSTR_MODIFICACION_2);
        dni = campo(Txt.CAMPO_DNI);
        nombre = campo(Txt.CAMPO_NOMBRE);
        telefono = campo(Txt.CAMPO_TELEFONO);
        guardar = boton(Txt.BTN_GUARDAR, e -> guardar());
        botonCancelar();
        habilitarEdicion(false);
        mostrar(buscar);
    }

    private void habilitarEdicion(boolean si) {
        dni.setEnabled(si);
        nombre.setEnabled(si);
        telefono.setEnabled(si);
        guardar.setEnabled(si);
        buscarDni.setEditable(!si);
        buscar.setEnabled(!si);
        getRootPane().setDefaultButton(si ? guardar : buscar);
    }

    private void buscar() {
        try {
            original = gestor.consulta(buscarDni.getText());
            buscarDni.setText(original.getDni());
            dni.setText(original.getDni());
            nombre.setText(original.getNombre());
            telefono.setText(original.getTelefono());
            habilitarEdicion(true);
            nombre.requestFocusInWindow();
        } catch (ErrorApp e) {
            Avisos.error(this, e);
        }
    }

    private void guardar() {
        try {
            Tecnico nuevo = Tecnico.crear(dni.getText(), nombre.getText(), telefono.getText());
            if (nuevo.mismosDatos(original)) {
                Avisos.aviso(this, I18n.t(Txt.MSG_SIN_CAMBIOS));
                return;
            }
            gestor.modificacion(original.getDni(), nuevo);
            Avisos.info(this, I18n.t(Txt.MSG_MOD_OK, nuevo.getDni()));
            dispose();
        } catch (ErrorApp e) {
            Avisos.error(this, e);
        }
    }
}
