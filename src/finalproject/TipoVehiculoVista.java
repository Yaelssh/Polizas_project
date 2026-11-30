package finalproject;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class TipoVehiculoVista extends JPanel {

    protected JTextField txtId, txtTipo;
    protected JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar;
    protected JTable tabla;
    protected TipoVehiculoTM modeloTabla;

    public TipoVehiculoVista() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelForm = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        txtId = new JTextField(5);
        txtId.setEditable(false);
        txtTipo = new JTextField(20);
        btnAgregar = new JButton("Agregar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        panelForm.add(new JLabel("ID:"));
        panelForm.add(txtId);
        panelForm.add(new JLabel("Tipo:"));
        panelForm.add(txtTipo);
        panelForm.add(btnAgregar);
        panelForm.add(btnActualizar);
        panelForm.add(btnEliminar);
        panelForm.add(btnLimpiar);

        modeloTabla = new TipoVehiculoTM();
        tabla = new JTable(modeloTabla);

        add(panelForm, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public void actualizarTabla(List<TipoVehiculo> lista) {
        modeloTabla.llenar(lista);
    }
}