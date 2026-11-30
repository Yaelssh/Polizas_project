package finalproject;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class ClientesVista extends JPanel {

    protected JTextField txtId, txtNombreCompleto, txtEdad, txtRfc, txtTelefono, txtCorreo;
    protected JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar;
    protected JTable tabla;
    protected ClienteTM modeloTabla;

    public ClientesVista() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(3, 4, 8, 6));
        panelCampos.setBorder(BorderFactory.createTitledBorder("Registro de Clientes"));

        txtId = new JTextField();
        txtId.setEditable(false);
        txtNombreCompleto = new JTextField();
        txtEdad = new JTextField();
        txtRfc = new JTextField();
        txtTelefono = new JTextField();
        txtCorreo = new JTextField();

        panelCampos.add(new JLabel("ID:"));
        panelCampos.add(txtId);
        panelCampos.add(new JLabel("Nombre Completo:"));
        panelCampos.add(txtNombreCompleto);

        panelCampos.add(new JLabel("Edad:"));
        panelCampos.add(txtEdad);
        panelCampos.add(new JLabel("RFC:"));
        panelCampos.add(txtRfc);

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

        modeloTabla = new ClienteTM();
        tabla = new JTable(modeloTabla);

        add(panelNorte, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public void actualizarTabla(List<Cliente> lista) {
        modeloTabla.llenar(lista);
    }
}