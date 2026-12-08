package tecnicos;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.WindowConstants;

/**
 * Ventana principal ("menú de escritorio"): barra de menús desde la que se abren las
 * ventanas de cada operación, la imagen internacionalizada y la bandera del idioma activo.
 * <p>
 * Al cambiar de idioma se reconstruye la barra de menús y se vuelven a asignar todos los
 * textos e imágenes, de modo que el cambio es inmediato y no hace falta reiniciar.
 */
public class VentanaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    private final GestorTecnicos gestor;
    private final Runnable guardarConfig;
    private final JLabel titulo = new JLabel();
    private final JLabel bandera = new JLabel();
    private final JLabel portada = new JLabel();
    private final JLabel estadoRegistros = new JLabel();
    private final JLabel estadoIdioma = new JLabel();

    public VentanaPrincipal(GestorTecnicos gestor, Runnable guardarConfig) {
        this.gestor = gestor;
        this.guardarConfig = guardarConfig;
        setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                salir();
            }
        });

        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 20f));
        JPanel cabecera = new JPanel(new BorderLayout());
        cabecera.setBorder(BorderFactory.createEmptyBorder(10, 14, 6, 14));
        cabecera.add(titulo, BorderLayout.WEST);
        cabecera.add(bandera, BorderLayout.EAST);

        portada.setHorizontalAlignment(SwingConstants.CENTER);
        portada.setBorder(BorderFactory.createEmptyBorder(4, 14, 10, 14));

        JPanel barraEstado = new JPanel(new BorderLayout());
        Color linea = UIManager.getColor("Separator.foreground");
        barraEstado.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, linea == null ? Color.GRAY : linea),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)));
        barraEstado.add(estadoRegistros, BorderLayout.WEST);
        barraEstado.add(estadoIdioma, BorderLayout.EAST);
        estadoIdioma.setHorizontalTextPosition(SwingConstants.LEADING);
        estadoIdioma.setIconTextGap(6);

        add(cabecera, BorderLayout.NORTH);
        add(portada, BorderLayout.CENTER);
        add(barraEstado, BorderLayout.SOUTH);

        aplicarIdioma();
        pack();
        setMinimumSize(new Dimension(560, getHeight()));
        setLocationRelativeTo(null);
    }

    /** Asigna todos los textos e imágenes del idioma activo. */
    public final void aplicarIdioma() {
        setTitle(I18n.t(Txt.APP_TITULO));
        titulo.setText(I18n.t(Txt.APP_TITULO));
        setJMenuBar(crearMenu());

        List<String> errores = new ArrayList<>();
        bandera.setIcon(cargar(Idioma.IMG_BANDERA, 40, errores));
        portada.setIcon(cargar(Idioma.IMG_PORTADA, 0, errores));
        estadoIdioma.setIcon(cargar(Idioma.IMG_BANDERA, 14, errores));
        estadoIdioma.setText(I18n.t(Txt.ESTADO_IDIOMA, I18n.getActual().getNombre()));
        actualizarEstado();
        revalidate();
        repaint();
        if (isShowing()) {
            pack();
        }
        // Una imagen que falta sólo se notifica una vez aunque se use en varios sitios.
        for (String e : new java.util.LinkedHashSet<>(errores)) {
            Avisos.error(this, e);
        }
    }

    private ImageIcon cargar(int indice, int alto, List<String> errores) {
        try {
            return I18n.imagen(I18n.getActual(), indice, alto);
        } catch (ErrorApp e) {
            errores.add(e.getLocalizedMessage());
            return null;
        }
    }

    private void actualizarEstado() {
        estadoRegistros.setText(I18n.t(Txt.ESTADO_REGISTROS, gestor.numero()));
    }

    // -------------------------------------------------------------------- Menú

    private JMenuBar crearMenu() {
        JMenuBar barra = new JMenuBar();

        JMenu archivo = new JMenu(I18n.t(Txt.MENU_ARCHIVO));
        archivo.add(item(Txt.MENU_GUARDAR, KeyEvent.VK_S, e -> guardarConMensaje()));
        archivo.add(item(Txt.MENU_RECARGAR_DATOS, KeyEvent.VK_O, e -> recargarDatos()));
        archivo.addSeparator();
        archivo.add(item(Txt.MENU_SALIR, KeyEvent.VK_Q, e -> salir()));
        barra.add(archivo);

        JMenu tecnicos = new JMenu(I18n.t(Txt.MENU_TECNICOS));
        tecnicos.add(item(Txt.MENU_ALTA, KeyEvent.VK_N, e -> operacion(() -> new DialogoAlta(this, gestor))));
        tecnicos.add(item(Txt.MENU_BAJA, KeyEvent.VK_D, e -> operacion(() -> new DialogoBaja(this, gestor))));
        tecnicos.add(item(Txt.MENU_CONSULTA, KeyEvent.VK_F,
                e -> operacion(() -> new DialogoConsulta(this, gestor))));
        tecnicos.add(item(Txt.MENU_MODIFICACION, KeyEvent.VK_E,
                e -> operacion(() -> new DialogoModificacion(this, gestor))));
        tecnicos.addSeparator();
        tecnicos.add(item(Txt.MENU_LISTADO, KeyEvent.VK_L, e -> operacion(() -> new DialogoListado(this, gestor))));
        barra.add(tecnicos);

        // El menú de idiomas se genera a partir del fichero: un idioma añadido al fichero
        // aparece aquí y uno eliminado desaparece, sin recompilar.
        JMenu idioma = new JMenu(I18n.t(Txt.MENU_IDIOMA));
        ButtonGroup grupo = new ButtonGroup();
        for (Idioma i : I18n.getIdiomas()) {
            JRadioButtonMenuItem it = new JRadioButtonMenuItem(i.getNombre());
            try {
                it.setIcon(I18n.imagen(i, Idioma.IMG_BANDERA, 14));
            } catch (ErrorApp ignorada) {
                // sin bandera en el menú; el error se muestra al activar ese idioma
            }
            it.setSelected(i == I18n.getActual());
            it.addActionListener(e -> cambiarIdioma(i));
            grupo.add(it);
            idioma.add(it);
        }
        idioma.addSeparator();
        idioma.add(item(Txt.MENU_RECARGAR, KeyEvent.VK_R, e -> recargarIdiomas()));
        barra.add(idioma);

        JMenu ayuda = new JMenu(I18n.t(Txt.MENU_AYUDA));
        ayuda.add(item(Txt.MENU_ACERCA, 0, e -> acercaDe()));
        barra.add(ayuda);
        return barra;
    }

    private JMenuItem item(Txt texto, int tecla, ActionListener accion) {
        JMenuItem it = new JMenuItem(I18n.t(texto));
        if (tecla != 0) {
            it.setAccelerator(KeyStroke.getKeyStroke(tecla, InputEvent.CTRL_DOWN_MASK));
        }
        it.addActionListener(accion);
        return it;
    }

    /** Abre una ventana de operación (modal) y al cerrarse actualiza la barra de estado. */
    private void operacion(Runnable abrir) {
        abrir.run();
        actualizarEstado();
    }

    // ------------------------------------------------------------- Acciones

    private void cambiarIdioma(Idioma i) {
        I18n.setActual(i);
        guardarConfig.run();
        aplicarIdioma();
        avisarSiIncompleto(this);
    }

    /** Si el idioma activo tiene menos cadenas de las necesarias, avisa de ello. */
    public static void avisarSiIncompleto(java.awt.Component padre) {
        if (I18n.actualIncompleto()) {
            Idioma a = I18n.getActual();
            Avisos.aviso(padre, I18n.t(Txt.AVISO_CADENAS, a.getNombre(), a.numCadenas(),
                    Txt.values().length, I18n.getRespaldo().getNombre()));
        }
    }

    private void recargarIdiomas() {
        boolean eliminado = false;
        try {
            I18n.cargar(I18n.getFicheroIdiomas(), Main.getDirBase());
        } catch (FicheroIdiomas.ErrorFormato e) {
            if (I18n.getActual() == null && I18n.hayIdiomas()) {
                I18n.setActual(I18n.getRespaldo());
            }
            aplicarIdioma();
            Avisos.error(this, I18n.t(Txt.ERR_IDIOMAS, I18n.getFicheroIdiomas(),
                    e.getDetalle().getLocalizedMessage()));
            return;
        }
        if (I18n.getActual() == null) {
            I18n.setActual(I18n.getRespaldo());
            guardarConfig.run();
            eliminado = true;
        }
        aplicarIdioma();
        if (eliminado) {
            Avisos.aviso(this, I18n.t(Txt.AVISO_IDIOMA_ELIMINADO, I18n.getActual().getNombre()));
        }
        avisarSiIncompleto(this);
        Avisos.info(this, I18n.t(Txt.MSG_IDIOMAS_RECARGADOS, I18n.getIdiomas().size(), I18n.getFicheroIdiomas()));
    }

    private boolean guardar() {
        try {
            gestor.guardar();
            return true;
        } catch (ErrorApp e) {
            Avisos.error(this, e);
            return false;
        }
    }

    private void acercaDe() {
        ImageIcon icono = null;
        try {
            icono = I18n.imagen(I18n.getActual(), Idioma.IMG_BANDERA, 48);
        } catch (ErrorApp ignorada) {
            // se muestra sin icono
        }
        Avisos.info(this, I18n.t(Txt.TIT_ACERCA), I18n.t(Txt.MSG_ACERCA, I18n.nombresIdiomas()), icono);
    }

    /** Al salir se sobrescribe el fichero TSV con los datos en memoria. */
    private void salir() {
        if (!guardar() && !Avisos.confirmar(this, I18n.t(Txt.MSG_SALIR_SIN_GUARDAR))) {
            return;
        }
        dispose();
        System.exit(0);
    }

    /**
     * Vuelve a leer tecnicos.tsv (por ejemplo, tras editarlo con un editor de texto con la
     * aplicación abierta). Si hay cambios sin guardar, pide confirmación antes.
     */
    private void recargarDatos() {
        if (gestor.isModificado() && !Avisos.confirmar(this, I18n.t(Txt.MSG_CONFIRMAR_RECARGAR_DATOS))) {
            return;
        }
        String error = Main.cargarDatos(gestor);
        actualizarEstado();
        if (error != null) {
            Avisos.error(this, error);
        } else {
            Avisos.info(this, I18n.t(Txt.MSG_DATOS_RECARGADOS, gestor.numero(), gestor.getFichero()));
        }
    }

    /** Guardado explícito desde el menú, con mensaje de confirmación. */
    private void guardarConMensaje() {
        if (guardar()) {
            Avisos.info(this, I18n.t(Txt.MSG_GUARDADO_OK, gestor.numero(), gestor.getFichero()));
        }
    }
}
