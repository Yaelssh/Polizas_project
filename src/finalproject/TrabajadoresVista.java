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

public class TrabajadoresVista extends JPanel {

    protected JTextField txtIdTrabajador, txtNumColaborador, txtPrimerNombre,
            txtSegundoNombre, txtApellidoPaterno, txtApellidoMaterno, txtTelefono, txtCorreo;
    protected JComboBox<Rol> cmbRol;
    protected JComboBox<Agencia> cmbAgencia;
    protected JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar;
    protected JTable tabla;
    protected TrabajadorTM modeloTabla;

    public TrabajadoresVista() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(5, 4, 8, 6));
        panelCampos.setBorder(BorderFactory.createTitledBorder("Datos del Trabajador"));

        txtIdTrabajador = new JTextField();
        txtIdTrabajador.setEditable(false);
        txtNumColaborador = new JTextField();

        cmbRol = new JComboBox<>(new Rol[]{Rol.ADMIN, Rol.AGENTE, Rol.VENDEDOR});
        cmbAgencia = new JComboBox<>();

        txtPrimerNombre = new JTextField();
        txtSegundoNombre = new JTextField();
        txtApellidoPaterno = new JTextField();
        txtApellidoMaterno = new JTextField();
        txtTelefono = new JTextField();
        txtCorreo = new JTextField();

        panelCampos.add(new JLabel("ID Trabajador:"));
        panelCampos.add(txtIdTrabajador);
        panelCampos.add(new JLabel("Núm. Colaborador:"));
        panelCampos.add(txtNumColaborador);

        panelCampos.add(new JLabel("Puesto / Rol:"));
        panelCampos.add(cmbRol);
        panelCampos.add(new JLabel("Agencia:"));
        panelCampos.add(cmbAgencia);

        panelCampos.add(new JLabel("Primer Nombre:"));
        panelCampos.add(txtPrimerNombre);
        panelCampos.add(new JLabel("Segundo Nombre:"));
        panelCampos.add(txtSegundoNombre);

        panelCampos.add(new JLabel("Apellido Paterno:"));
        panelCampos.add(txtApellidoPaterno);
        panelCampos.add(new JLabel("Apellido Materno:"));
        panelCampos.add(txtApellidoMaterno);

        panelCampos.add(new JLabel("Teléfono:"));
        panelCampos.add(txtTelefono);
        panelCampos.add(new JLabel("Correo:"));
        panelCampos.add(txtCorreo);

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

        modeloTabla = new TrabajadorTM();
        tabla = new JTable(modeloTabla);

        add(panelNorte, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public void actualizarAgencias(List<Agencia> agencias) {
        cmbAgencia.removeAllItems();
        for (Agencia a : agencias) {
            cmbAgencia.addItem(a);
        }
    }

    public void actualizarTabla(List<Trabajador> lista) {
        modeloTabla.llenar(lista);
    }
}