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

public class DomiciliosVista extends JPanel {

    protected JTextField txtId, txtEstado, txtMunicipio, txtColonia, txtCalle, txtNumero;
    protected JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar;
    protected JTable tabla;
    protected DomicilioTM modeloTabla;

    public DomiciliosVista() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(3, 4, 8, 6));
        panelCampos.setBorder(BorderFactory.createTitledBorder("Registro de Direcciones"));

        txtId = new JTextField();
        txtId.setEditable(false);
        txtEstado = new JTextField();
        txtMunicipio = new JTextField();
        txtColonia = new JTextField();
        txtCalle = new JTextField();
        txtNumero = new JTextField();

        panelCampos.add(new JLabel("ID:"));
        panelCampos.add(txtId);
        panelCampos.add(new JLabel("Estado:"));
        panelCampos.add(txtEstado);

        panelCampos.add(new JLabel("Municipio:"));
        panelCampos.add(txtMunicipio);
        panelCampos.add(new JLabel("Colonia:"));
        panelCampos.add(txtColonia);

        panelCampos.add(new JLabel("Calle:"));
        panelCampos.add(txtCalle);
        panelCampos.add(new JLabel("Número:"));
        panelCampos.add(txtNumero);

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

        modeloTabla = new DomicilioTM();
        tabla = new JTable(modeloTabla);

        add(panelNorte, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public void actualizarTabla(List<Domicilio> lista) {
        modeloTabla.llenar(lista);
    }
}