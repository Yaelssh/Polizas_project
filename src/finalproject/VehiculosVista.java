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

public class VehiculosVista extends JPanel {

    protected JTextField txtId, txtTipo, txtMarca, txtModelo;
    protected JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar;
    protected JTable tabla;
    protected VehiculoTM modeloTabla;

    public VehiculosVista() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(2, 4, 8, 6));
        panelCampos.setBorder(BorderFactory.createTitledBorder("Registro de Vehículos"));

        txtId = new JTextField();
        txtId.setEditable(false);
        txtTipo = new JTextField();
        txtMarca = new JTextField();
        txtModelo = new JTextField();

        panelCampos.add(new JLabel("ID:"));
        panelCampos.add(txtId);
        panelCampos.add(new JLabel("Tipo (Sedán, SUV, Pickup...):"));
        panelCampos.add(txtTipo);

        panelCampos.add(new JLabel("Marca:"));
        panelCampos.add(txtMarca);
        panelCampos.add(new JLabel("Modelo:"));
        panelCampos.add(txtModelo);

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

        modeloTabla = new VehiculoTM();
        tabla = new JTable(modeloTabla);

        add(panelNorte, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public void actualizarTabla(List<Vehiculo> lista) {
        modeloTabla.llenar(lista);
    }
}