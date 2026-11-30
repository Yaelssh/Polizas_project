package finalproject;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class ReportesVista extends JPanel {

    protected JTextField txtIdReporte, txtFechaReporte;
    protected JComboBox<Poliza> cmbPoliza;
    protected JComboBox<String> cmbEstadoReporte;
    protected JTextArea txtDescripcion;
    protected JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar;
    protected JTable tabla;
    protected ReporteTM modeloTabla;

    public ReportesVista() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(2, 4, 8, 6));
        txtIdReporte = new JTextField();
        txtIdReporte.setEditable(false);
        cmbPoliza = new JComboBox<>();
        txtFechaReporte = new JTextField();
        cmbEstadoReporte = new JComboBox<>(new String[]{
            "Abierto", "En Revisión", "En Proceso", "Cerrado"
        });
        cmbEstadoReporte.setEditable(true);

        panelCampos.add(new JLabel("ID Reporte:"));
        panelCampos.add(txtIdReporte);
        panelCampos.add(new JLabel("Póliza:"));
        panelCampos.add(cmbPoliza);

        panelCampos.add(new JLabel("Fecha Reporte (AAAA-MM-DD):"));
        panelCampos.add(txtFechaReporte);
        panelCampos.add(new JLabel("Estado del Reporte:"));
        panelCampos.add(cmbEstadoReporte);

        txtDescripcion = new JTextArea(3, 40);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        JPanel panelDescripcion = new JPanel(new BorderLayout(5, 5));
        panelDescripcion.add(new JLabel("Descripción del incidente / siniestro:"), BorderLayout.NORTH);
        panelDescripcion.add(new JScrollPane(txtDescripcion), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        btnAgregar = new JButton("Registrar Reporte");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);

        JPanel panelNorte = new JPanel(new BorderLayout(8, 8));
        panelNorte.setBorder(BorderFactory.createTitledBorder("Gestión de Reportes y Siniestros"));
        panelNorte.add(panelCampos, BorderLayout.NORTH);
        panelNorte.add(panelDescripcion, BorderLayout.CENTER);
        panelNorte.add(panelBotones, BorderLayout.SOUTH);

        modeloTabla = new ReporteTM();
        tabla = new JTable(modeloTabla);

        add(panelNorte, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public void actualizarTabla(List<Reporte> lista) {
        modeloTabla.llenar(lista);
    }
}
