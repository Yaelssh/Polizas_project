package finalproject;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class PolizasActivasVista extends JPanel {

    protected JTextField txtBuscar;
    protected JButton btnRefrescar;
    protected JLabel lblTotal;
    protected JTable tabla;
    protected PolizasActivasTM modeloTabla;

    public PolizasActivasVista() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelSuperior = new JPanel(new BorderLayout(10, 5));
        panelSuperior.setBorder(BorderFactory.createTitledBorder("Consulta de Pólizas Activas"));

        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        txtBuscar = new JTextField(28);
        btnRefrescar = new JButton("Actualizar");

        panelBusqueda.add(new JLabel("Buscar (póliza, cliente, placas, aseguradora):"));
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnRefrescar);

        JPanel panelContador = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        lblTotal = new JLabel("Pólizas activas: 0");
        panelContador.add(lblTotal);

        panelSuperior.add(panelBusqueda, BorderLayout.WEST);
        panelSuperior.add(panelContador, BorderLayout.EAST);

        modeloTabla = new PolizasActivasTM();
        tabla = new JTable(modeloTabla);
        tabla.setAutoCreateRowSorter(true);

        add(panelSuperior, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }
}