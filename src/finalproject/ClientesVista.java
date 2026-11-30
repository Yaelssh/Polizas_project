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

public class ClientesVista extends JPanel {

    protected JTextField txtIdCliente, txtPrimerNombre, txtSegundoNombre,
            txtApellidoPaterno, txtApellidoMaterno, txtTelefono, txtCorreo, txtRfc;
    protected JComboBox<Estado> cmbEstado;
    protected JComboBox<Municipio> cmbMunicipio;
    protected JComboBox<Colonia> cmbColonia;
    protected JTextField txtCodigoPostal, txtCalle, txtNumExterior, txtNumInterior;
    protected JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar;
    protected JTable tabla;
    protected ClienteTM modeloTabla;

    public ClientesVista() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Sección 1: Datos Personales
        JPanel panelPersona = new JPanel(new GridLayout(4, 4, 8, 6));
        panelPersona.setBorder(BorderFactory.createTitledBorder("Datos del Cliente"));

        txtIdCliente = new JTextField();
        txtIdCliente.setEditable(false);
        txtRfc = new JTextField();
        txtPrimerNombre = new JTextField();
        txtSegundoNombre = new JTextField();
        txtApellidoPaterno = new JTextField();
        txtApellidoMaterno = new JTextField();
        txtTelefono = new JTextField();
        txtCorreo = new JTextField();

        panelPersona.add(new JLabel("ID Cliente:"));
        panelPersona.add(txtIdCliente);
        panelPersona.add(new JLabel("RFC:"));
        panelPersona.add(txtRfc);

        panelPersona.add(new JLabel("Primer Nombre:"));
        panelPersona.add(txtPrimerNombre);
        panelPersona.add(new JLabel("Segundo Nombre:"));
        panelPersona.add(txtSegundoNombre);

        panelPersona.add(new JLabel("Apellido Paterno:"));
        panelPersona.add(txtApellidoPaterno);
        panelPersona.add(new JLabel("Apellido Materno:"));
        panelPersona.add(txtApellidoMaterno);

        panelPersona.add(new JLabel("Teléfono:"));
        panelPersona.add(txtTelefono);
        panelPersona.add(new JLabel("Correo:"));
        panelPersona.add(txtCorreo);

        // Sección 2: Domicilio
        JPanel panelDomicilio = new JPanel(new GridLayout(4, 4, 8, 6));
        panelDomicilio.setBorder(BorderFactory.createTitledBorder("Domicilio"));

        cmbEstado = new JComboBox<>();
        cmbMunicipio = new JComboBox<>();
        cmbColonia = new JComboBox<>();
        txtCodigoPostal = new JTextField();
        txtCodigoPostal.setEditable(false);
        txtCalle = new JTextField();
        txtNumExterior = new JTextField();
        txtNumInterior = new JTextField();

        panelDomicilio.add(new JLabel("Estado:"));
        panelDomicilio.add(cmbEstado);
        panelDomicilio.add(new JLabel("Municipio:"));
        panelDomicilio.add(cmbMunicipio);

        panelDomicilio.add(new JLabel("Colonia:"));
        panelDomicilio.add(cmbColonia);
        panelDomicilio.add(new JLabel("Código Postal:"));
        panelDomicilio.add(txtCodigoPostal);

        panelDomicilio.add(new JLabel("Calle:"));
        panelDomicilio.add(txtCalle);
        panelDomicilio.add(new JLabel("Núm. Exterior:"));
        panelDomicilio.add(txtNumExterior);

        panelDomicilio.add(new JLabel("Núm. Interior:"));
        panelDomicilio.add(txtNumInterior);
        panelDomicilio.add(new JLabel());
        panelDomicilio.add(new JLabel());

        JPanel panelFormularios = new JPanel(new GridLayout(1, 2, 10, 0));
        panelFormularios.add(panelPersona);
        panelFormularios.add(panelDomicilio);

        // Botonera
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
        panelNorte.add(panelFormularios, BorderLayout.CENTER);
        panelNorte.add(panelBotones, BorderLayout.SOUTH);

        modeloTabla = new ClienteTM();
        tabla = new JTable(modeloTabla);

        add(panelNorte, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public void actualizarTabla(List<Cliente> lista) {
        modeloTabla.llenar(lista);
    }
}