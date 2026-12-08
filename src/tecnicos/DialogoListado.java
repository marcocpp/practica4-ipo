package tecnicos;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.regex.Pattern;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

/** Listado de todos los técnicos en una tabla ordenable y filtrable (consulta ampliada). */
public class DialogoListado extends DialogoBase {

    private static final long serialVersionUID = 1L;

    private final TableRowSorter<TableModel> ordenador;
    private final JTextField filtro;
    private final JLabel estado = new JLabel();
    private final int total;

    public DialogoListado(JFrame padre, GestorTecnicos gestor) {
        super(padre, gestor, Txt.TIT_LISTADO);
        DefaultTableModel modelo = new DefaultTableModel(new Object[] {
            I18n.t(Txt.COL_DNI), I18n.t(Txt.COL_NOMBRE), I18n.t(Txt.COL_TELEFONO)}, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int f, int c) {
                return false;
            }
        };
        for (Tecnico t : gestor.todos()) {
            modelo.addRow(new Object[] {t.getDni(), t.getNombre(), t.getTelefono()});
        }
        total = modelo.getRowCount();
        JTable tabla = new JTable(modelo);
        ordenador = new TableRowSorter<TableModel>(modelo);
        tabla.setRowSorter(ordenador);
        tabla.setFillsViewportHeight(true);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(240);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setPreferredSize(new Dimension(560, 300));

        filtro = campo(Txt.FILTRO);
        filtro.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { filtrar(); }
            @Override public void removeUpdate(DocumentEvent e) { filtrar(); }
            @Override public void changedUpdate(DocumentEvent e) { filtrar(); }
        });
        JPanel centro = new JPanel(new BorderLayout(0, 6));
        centro.add(scroll, BorderLayout.CENTER);
        centro.add(estado, BorderLayout.SOUTH);
        java.awt.GridBagConstraints c = new java.awt.GridBagConstraints();
        c.gridy = 1;
        c.gridx = 0;
        c.gridwidth = 3;
        c.weightx = 1;
        c.weighty = 1;
        c.fill = java.awt.GridBagConstraints.BOTH;
        c.insets = new java.awt.Insets(6, 0, 0, 0);
        formulario.add(centro, c);
        filtrar();

        JButton cerrar = boton(Txt.BTN_CERRAR, e -> dispose());
        setResizable(true);
        mostrar(cerrar);
    }

    private void filtrar() {
        String s = filtro.getText().trim();
        ordenador.setRowFilter(s.isEmpty() ? null
                : RowFilter.<TableModel, Integer>regexFilter("(?iu)" + Pattern.quote(s)));
        estado.setText(I18n.t(Txt.ESTADO_LISTADO, ordenador.getViewRowCount(), total));
    }
}
