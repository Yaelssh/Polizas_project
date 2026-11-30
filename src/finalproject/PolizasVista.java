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
import javax.swing.JTextField;

public class PolizasVista extends JPanel {

    protected JTextField txtId, txtNumPoliza, txtDatosCliente, txtPlacas, txtAseguradora, txtFechaInicio, txtFechaFin, txtPrecio;
    protected JComboBox<Cliente> cmbCliente;
    protected JComboBox<Vehiculo> cmbVehiculo;
    protected JComboBox<Cobertura> cmbCobertura;
    protected JComboBox<Agente> cmbAgente;
    protected JComboBox<EstadoPoliza> cmbEstado;
    protected JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar;
    protected JTable tabla;
    protected PolizaTM modeloTabla;

    public PolizasVista() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(7, 4, 8, 6));
        panelCampos.setBorder(BorderFactory.createTitledBorder("Registro de Póliza"));

        txtId = new JTextField();
        txtId.setEditable(false);
        txtNumPoliza = new JTextField();
        cmbCliente = new JComboBox<>();
        txtDatosCliente = new JTextField();
        txtDatosCliente.setEditable(false);
        cmbVehiculo = new JComboBox<>();
        txtPlacas = new JTextField();
        cmbCobertura = new JComboBox<>();
        txtAseguradora = new JTextField();
        cmbAgente = new JComboBox<>();
        txtPrecio = new JTextField();
        txtFechaInicio = new JTextField();
        txtFechaFin = new JTextField();
        cmbEstado = new JComboBox<>(EstadoPoliza.values());

        panelCampos.add(new JLabel("ID Póliza:"));
        panelCampos.add(txtId);
        panelCampos.add(new JLabel("Número de Póliza:"));
        panelCampos.add(txtNumPoliza);

        panelCampos.add(new JLabel("Cliente:"));
        panelCampos.add(cmbCliente);
        panelCampos.add(new JLabel("Datos del Cliente:"));
        panelCampos.add(txtDatosCliente);

        panelCampos.add(new JLabel("Vehículo:"));
        panelCampos.add(cmbVehiculo);
        panelCampos.add(new JLabel("Placas del Vehículo:"));
        panelCampos.add(txtPlacas);

        panelCampos.add(new JLabel("Tipo de Cobertura:"));
        panelCampos.add(cmbCobertura);
        panelCampos.add(new JLabel("Aseguradora:"));
        panelCampos.add(txtAseguradora);

        panelCampos.add(new JLabel("Agente:"));
        panelCampos.add(cmbAgente);
        panelCampos.add(new JLabel("Precio ($):"));
        panelCampos.add(txtPrecio);

        panelCampos.add(new JLabel("Fecha Inicio (AAAA-MM-DD):"));
        panelCampos.add(txtFechaInicio);
        panelCampos.add(new JLabel("Fecha Fin (AAAA-MM-DD):"));
        panelCampos.add(txtFechaFin);

        panelCampos.add(new JLabel("Estado:"));
        panelCampos.add(cmbEstado);
        panelCampos.add(new JLabel());
        panelCampos.add(new JLabel());

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        btnAgregar = new JButton("Agregar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");
        panelBotones.add(btnAgregar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);

        JPanel panelNorte = new JPanel(new BorderLayout(5, 5));
        panelNorte.add(panelCampos, BorderLayout.CENTER);
        panelNorte.add(panelBotones, BorderLayout.SOUTH);

        modeloTabla = new PolizaTM();
        tabla = new JTable(modeloTabla);

        add(panelNorte, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public void actualizarTabla(List<Poliza> lista) {
        modeloTabla.llenar(lista);
    }
}