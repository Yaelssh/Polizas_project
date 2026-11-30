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

    protected JTextField txtId, txtNombreCompleto, txtNumColaborador, txtAgencia, txtTelefono, txtCorreo;
    protected JComboBox<Rol> cmbRol;
    protected JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar;
    protected JTable tabla;
    protected TrabajadorTM modeloTabla;

    public TrabajadoresVista() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(4, 4, 8, 6));
        panelCampos.setBorder(BorderFactory.createTitledBorder("Registro de Trabajadores / Agentes"));

        txtId = new JTextField();
        txtId.setEditable(false);
        txtNombreCompleto = new JTextField();
        txtNumColaborador = new JTextField();
        cmbRol = new JComboBox<>(new Rol[]{Rol.AGENTE, Rol.ADMIN, Rol.VENDEDOR});
        txtAgencia = new JTextField();
        txtTelefono = new JTextField();
        txtCorreo = new JTextField();

        panelCampos.add(new JLabel("ID:"));
        panelCampos.add(txtId);
        panelCampos.add(new JLabel("Nombre Completo:"));
        panelCampos.add(txtNombreCompleto);

        panelCampos.add(new JLabel("Num. Colaborador:"));
        panelCampos.add(txtNumColaborador);
        panelCampos.add(new JLabel("Rol:"));
        panelCampos.add(cmbRol);

        panelCampos.add(new JLabel("Agencia:"));
        panelCampos.add(txtAgencia);
        panelCampos.add(new JLabel("Teléfono:"));
        panelCampos.add(txtTelefono);

        panelCampos.add(new JLabel("Correo:"));
        panelCampos.add(txtCorreo);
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

        modeloTabla = new TrabajadorTM();
        tabla = new JTable(modeloTabla);

        add(panelNorte, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public void actualizarTabla(List<Trabajador> lista) {
        modeloTabla.llenar(lista);
    }
}