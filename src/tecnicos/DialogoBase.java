package tecnicos;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.WindowConstants;

/**
 * Base de las ventanas de operación: diálogo modal hijo de la ventana principal, con
 * título traducido, zona de formulario, fila de botones, Intro = botón por defecto y
 * Escape = cancelar. Cada operación abre una ventana nueva que se destruye al terminar.
 */
public abstract class DialogoBase extends JDialog {

    private static final long serialVersionUID = 1L;

    protected final GestorTecnicos gestor;
    protected final JPanel formulario = new JPanel(new GridBagLayout());
    private final JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    private int fila = 0;

    protected DialogoBase(JFrame padre, GestorTecnicos gestor, Txt titulo) {
        super(padre, I18n.t(titulo), true);
        this.gestor = gestor;
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        JPanel raiz = new JPanel(new BorderLayout(0, 8));
        raiz.setBorder(BorderFactory.createEmptyBorder(12, 14, 8, 14));
        raiz.add(formulario, BorderLayout.CENTER);
        raiz.add(botones, BorderLayout.SOUTH);
        setContentPane(raiz);

        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "cerrar");
        getRootPane().getActionMap().put("cerrar", new AbstractAction() {
            private static final long serialVersionUID = 1L;

            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                dispose();
            }
        });
    }

    /** Texto explicativo que ocupa toda la fila. */
    protected JLabel instruccion(Txt clave) {
        JLabel l = new JLabel(I18n.t(clave));
        GridBagConstraints c = base();
        c.gridx = 0;
        c.gridwidth = 3;
        c.insets = new Insets(fila == 0 ? 0 : 10, 0, 6, 0);
        formulario.add(l, c);
        fila++;
        return l;
    }

    /** Fila "etiqueta: [campo] [extra]". */
    protected JTextField campo(Txt etiqueta, JComponent extra) {
        JTextField t = new JTextField(22);
        JLabel l = new JLabel(I18n.t(etiqueta));
        l.setLabelFor(t);
        GridBagConstraints c = base();
        c.gridx = 0;
        formulario.add(l, c);
        c = base();
        c.gridx = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        formulario.add(t, c);
        if (extra != null) {
            c = base();
            c.gridx = 2;
            formulario.add(extra, c);
        }
        fila++;
        return t;
    }

    protected JTextField campo(Txt etiqueta) {
        return campo(etiqueta, null);
    }

    protected JButton boton(Txt texto, ActionListener accion) {
        JButton b = new JButton(I18n.t(texto));
        b.addActionListener(accion);
        botones.add(b);
        return b;
    }

    protected JButton botonCancelar() {
        return boton(Txt.BTN_CANCELAR, e -> dispose());
    }

    private GridBagConstraints base() {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = fila;
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(3, 0, 3, 8);
        return c;
    }

    /** Ajusta tamaño, centra respecto a la ventana principal y muestra (bloquea hasta cerrar). */
    public void mostrar(JButton porDefecto) {
        if (porDefecto != null) {
            getRootPane().setDefaultButton(porDefecto);
        }
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(getOwner());
        setVisible(true);
    }
}
