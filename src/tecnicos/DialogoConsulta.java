package tecnicos;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;

/**
 * Consulta (leer): pide el DNI. Si lo encuentra, esta ventana se cierra y se abre la
 * ficha del técnico en una ventana nueva.
 */
public class DialogoConsulta extends DialogoBase {

    private static final long serialVersionUID = 1L;

    private final JFrame padre;
    private final JTextField dni;

    public DialogoConsulta(JFrame padre, GestorTecnicos gestor) {
        super(padre, gestor, Txt.TIT_CONSULTA);
        this.padre = padre;
        instruccion(Txt.INSTR_CONSULTA);
        dni = campo(Txt.CAMPO_DNI);
        JButton buscar = boton(Txt.BTN_BUSCAR, e -> buscar());
        botonCancelar();
        mostrar(buscar);
    }

    private void buscar() {
        try {
            Tecnico t = gestor.consulta(dni.getText());
            dispose();
            new DialogoFicha(padre, gestor, t);
        } catch (ErrorApp e) {
            Avisos.error(this, e);
        }
    }
}
