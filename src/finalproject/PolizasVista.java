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

    protected JTextField txtIdPoliza, txtNumPoliza, txtPrecio, txtFechaInicio, txtFechaFin;
    protected JComboBox<Cliente> cmbCliente;
    protected JComboBox<Vehiculo> cmbVehiculo;
    protected JComboBox<Agencia> cmbAgencia;
    protected JComboBox<Aseguradora> cmbAseguradora;
    protected JComboBox<Cobertura> cmbCobertura;
    protected JComboBox<Agente> cmbAgente;
    protected JComboBox<EstadoPoliza> cmbEstado;
    protected JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar;
    protected JTable tabla;
    protected PolizaTM modeloTabla;

    public PolizasVista() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(6, 4, 8, 6));
        panelCampos.setBorder(BorderFactory.createTitledBorder("Emisión y Administración de Pólizas"));

        txtIdPoliza = new JTextField();
        txtIdPoliza.setEditable(false);
        txtNumPoliza = new JTextField();

        cmbCliente = new JComboBox<>();
        cmbVehiculo = new JComboBox<>();
        cmbAgencia = new JComboBox<>();
        cmbAseguradora = new JComboBox<>();
        cmbCobertura = new JComboBox<>();
        cmbAgente = new JComboBox<>();
        cmbEstado = new JComboBox<>(EstadoPoliza.values());

        txtPrecio = new JTextField();
        txtFechaInicio = new JTextField();
        txtFechaFin = new JTextField();

        panelCampos.add(new JLabel("ID Póliza:"));
        panelCampos.add(txtIdPoliza);
        panelCampos.add(new JLabel("Número de Póliza:"));
        panelCampos.add(txtNumPoliza);

        panelCampos.add(new JLabel("Cliente:"));
        panelCampos.add(cmbCliente);
        panelCampos.add(new JLabel("Vehículo del Cliente:"));
        panelCampos.add(cmbVehiculo);

        panelCampos.add(new JLabel("Agencia:"));
        panelCampos.add(cmbAgencia);
        panelCampos.add(new JLabel("Aseguradora:"));
        panelCampos.add(cmbAseguradora);

        panelCampos.add(new JLabel("Cobertura:"));
        panelCampos.add(cmbCobertura);
        panelCampos.add(new JLabel("Agente Emisor:"));
        panelCampos.add(cmbAgente);

        panelCampos.add(new JLabel("Fecha Inicio (AAAA-MM-DD):"));
        panelCampos.add(txtFechaInicio);
        panelCampos.add(new JLabel("Fecha Fin (AAAA-MM-DD):"));
        panelCampos.add(txtFechaFin);

        panelCampos.add(new JLabel("Precio ($):"));
        panelCampos.add(txtPrecio);
        panelCampos.add(new JLabel("Estado:"));
        panelCampos.add(cmbEstado);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        btnAgregar = new JButton("Emitir Póliza");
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