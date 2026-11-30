package finalproject;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class ModeloVista extends JPanel {

    protected JTextField txtId, txtNombre;
    protected JComboBox<Marca> cmbMarca;
    protected JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar;
    protected JTable tabla;
    protected ModeloTM modeloTabla;

    public ModeloVista() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelForm = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        txtId = new JTextField(5);
        txtId.setEditable(false);
        cmbMarca = new JComboBox<>();
        cmbMarca.setPreferredSize(new Dimension(160, 25));
        txtNombre = new JTextField(18);
        btnAgregar = new JButton("Agregar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        panelForm.add(new JLabel("ID:"));
        panelForm.add(txtId);
        panelForm.add(new JLabel("Marca:"));
        panelForm.add(cmbMarca);
        panelForm.add(new JLabel("Modelo:"));
        panelForm.add(txtNombre);
        panelForm.add(btnAgregar);
        panelForm.add(btnActualizar);
        panelForm.add(btnEliminar);
        panelForm.add(btnLimpiar);

        modeloTabla = new ModeloTM();
        tabla = new JTable(modeloTabla);

        add(panelForm, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public void actualizarMarcas(List<Marca> marcas) {
        cmbMarca.removeAllItems();
        for (Marca m : marcas) {
            cmbMarca.addItem(m);
        }
    }

    public void actualizarTabla(List<Modelo> lista) {
        modeloTabla.llenar(lista);
    }
}