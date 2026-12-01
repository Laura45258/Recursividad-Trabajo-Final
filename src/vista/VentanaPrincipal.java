package vista;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Rectangle;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import modelo.Columna;
import modelo.Predio;

/**
 * Vista: ventana principal con la columna a buscar, el tiempo de la busqueda,
 * el criterio y la tabla de predios. No contiene logica de negocio.
 */
public class VentanaPrincipal extends JFrame {

    private final JComboBox<Columna> cmbColumna = new JComboBox<>(Columna.values());
    private final JLabel lblTiempo = new JLabel("00:00:00.000");
    private final JButton btnBuscar = new JButton("Buscar");
    private final JTextField txtCriterio = new JTextField();
    private final PrediosTableModel modeloTabla = new PrediosTableModel();
    private final JTable tabla = new JTable(modeloTabla);
    private final JLabel lblEstado = new JLabel(" ");

    public VentanaPrincipal() {
        super("Ordenamiento Predios");
        configurarVentana();
        add(crearPanelBusqueda(), BorderLayout.NORTH);
        add(crearPanelTabla(), BorderLayout.CENTER);
        add(lblEstado, BorderLayout.SOUTH);
    }

    private void configurarVentana() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    }

    private JPanel crearPanelBusqueda() {
        cmbColumna.setFont(cmbColumna.getFont().deriveFont(Font.BOLD));
        cmbColumna.setPreferredSize(new Dimension(130, 40));
        lblTiempo.setFont(lblTiempo.getFont().deriveFont(Font.BOLD, 15f));
        lblTiempo.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        txtCriterio.setPreferredSize(new Dimension(300, 40));
        txtCriterio.setToolTipText("Escriba el inicio del valor a buscar");

        JPanel izquierda = new JPanel(new BorderLayout());
        izquierda.add(cmbColumna, BorderLayout.WEST);
        izquierda.add(lblTiempo, BorderLayout.CENTER);

        JPanel derecha = new JPanel(new BorderLayout());
        derecha.add(btnBuscar, BorderLayout.WEST);
        derecha.add(txtCriterio, BorderLayout.CENTER);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));
        panel.add(izquierda, BorderLayout.WEST);
        panel.add(derecha, BorderLayout.CENTER);
        return panel;
    }

    private JScrollPane crearPanelTabla() {
        tabla.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        tabla.setAutoCreateColumnsFromModel(true);
        tabla.setFillsViewportHeight(true);
        tabla.getColumnModel().getColumn(0).setPreferredWidth(70);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(260);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(150);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(380);
        tabla.getColumnModel().getColumn(4).setPreferredWidth(120);
        return new JScrollPane(tabla);
    }

    // ---- Metodos que usa el controlador ----

    public void agregarEscuchaBuscar(ActionListener escucha) {
        btnBuscar.addActionListener(escucha);
        txtCriterio.addActionListener(escucha); // tambien con Enter
    }

    public Columna getColumnaSeleccionada() {
        return (Columna) cmbColumna.getSelectedItem();
    }

    public String getCriterio() {
        return txtCriterio.getText();
    }

    public void mostrarPredios(List<Predio> predios) {
        modeloTabla.setPredios(predios);
        lblEstado.setText(" " + predios.size() + " predios cargados");
    }

    public void mostrarTiempo(String tiempo) {
        lblTiempo.setText(tiempo);
    }

    public void mostrarEstado(String mensaje) {
        lblEstado.setText(" " + mensaje);
    }

    /** Refresca la tabla (queda en el nuevo orden) y selecciona las filas encontradas. */
    public void mostrarResultado(List<Predio> ordenados, int primeraFila, int ultimaFila) {
        modeloTabla.setPredios(ordenados);
        tabla.clearSelection();
        if (primeraFila <= ultimaFila) {
            tabla.setRowSelectionInterval(primeraFila, ultimaFila);
            irAFila(primeraFila);
        }
    }

    private void irAFila(int fila) {
        Rectangle celda = tabla.getCellRect(fila, 0, true);
        Rectangle visible = tabla.getParent().getBounds();
        // se deja la primera coincidencia al inicio de la zona visible
        celda.height = visible.height;
        tabla.scrollRectToVisible(celda);
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Ordenamiento Predios", JOptionPane.INFORMATION_MESSAGE);
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
