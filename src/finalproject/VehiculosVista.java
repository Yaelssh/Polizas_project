package finalproject;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class VehiculosVista extends JPanel {

    protected JTextField txtIdVehiculo, txtPlacas, txtNumeroSerie, txtAnio;
    protected JComboBox<Cliente> cmbCliente;
    protected JComboBox<Marca> cmbMarca;
    protected JComboBox<Modelo> cmbModelo;
    protected JComboBox<TipoVehiculo> cmbTipoVehiculo;
    protected JCheckBox chkFiltrarCliente;
    protected JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar;
    protected JTable tabla;
    protected VehiculoTM modeloTabla;

    public VehiculosVista() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(4, 4, 8, 6));
        panelCampos.setBorder(BorderFactory.createTitledBorder("Registro de Vehículo por Cliente"));

        txtIdVehiculo = new JTextField();
        txtIdVehiculo.setEditable(false);
        cmbCliente = new JComboBox<>();
        txtPlacas = new JTextField();
        txtNumeroSerie = new JTextField();
        cmbMarca = new JComboBox<>();
        cmbModelo = new JComboBox<>();
        txtAnio = new JTextField();
        cmbTipoVehiculo = new JComboBox<>();

        panelCampos.add(new JLabel("ID Vehículo:"));
        panelCampos.add(txtIdVehiculo);
        panelCampos.add(new JLabel("Cliente Propietario:"));
        panelCampos.add(cmbCliente);

        panelCampos.add(new JLabel("Placas:"));
        panelCampos.add(txtPlacas);
        panelCampos.add(new JLabel("Número de Serie (VIN):"));
        panelCampos.add(txtNumeroSerie);

        panelCampos.add(new JLabel("Marca:"));
        panelCampos.add(cmbMarca);
        panelCampos.add(new JLabel("Modelo:"));
        panelCampos.add(cmbModelo);

        panelCampos.add(new JLabel("Año:"));
        panelCampos.add(txtAnio);
        panelCampos.add(new JLabel("Tipo de Vehículo:"));
        panelCampos.add(cmbTipoVehiculo);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        btnAgregar = new JButton("Agregar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");
        chkFiltrarCliente = new JCheckBox("Mostrar solo vehículos del cliente seleccionado");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(chkFiltrarCliente);

        JPanel panelNorte = new JPanel(new BorderLayout(5, 5));
        panelNorte.add(panelCampos, BorderLayout.CENTER);
        panelNorte.add(panelBotones, BorderLayout.SOUTH);

        modeloTabla = new VehiculoTM();
        tabla = new JTable(modeloTabla);

        add(panelNorte, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public void actualizarTabla(List<Vehiculo> lista) {
        modeloTabla.llenar(lista);
    }
}