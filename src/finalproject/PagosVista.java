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

public class PagosVista extends JPanel {

    protected JTextField txtIdPago, txtMonto, txtFechaPago;
    protected JComboBox<Poliza> cmbPoliza;
    protected JComboBox<String> cmbMetodoPago;
    protected JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar;
    protected JTable tabla;
    protected PagoTM modeloTabla;

    public PagosVista() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(3, 4, 8, 6));
        panelCampos.setBorder(BorderFactory.createTitledBorder("Registro de Pagos de Póliza"));

        txtIdPago = new JTextField();
        txtIdPago.setEditable(false);
        cmbPoliza = new JComboBox<>();
        txtMonto = new JTextField();
        txtFechaPago = new JTextField();
        cmbMetodoPago = new JComboBox<>(new String[]{
            "Efectivo", "Tarjeta de Crédito", "Tarjeta de Débito", "Transferencia"
        });
        cmbMetodoPago.setEditable(true);

        panelCampos.add(new JLabel("ID Pago:"));
        panelCampos.add(txtIdPago);
        panelCampos.add(new JLabel("Póliza:"));
        panelCampos.add(cmbPoliza);

        panelCampos.add(new JLabel("Monto ($):"));
        panelCampos.add(txtMonto);
        panelCampos.add(new JLabel("Fecha Pago (AAAA-MM-DD):"));
        panelCampos.add(txtFechaPago);

        panelCampos.add(new JLabel("Método de Pago:"));
        panelCampos.add(cmbMetodoPago);
        panelCampos.add(new JLabel());
        panelCampos.add(new JLabel());

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        btnAgregar = new JButton("Registrar Pago");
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

        modeloTabla = new PagoTM();
        tabla = new JTable(modeloTabla);

        add(panelNorte, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public void actualizarTabla(List<Pago> lista) {
        modeloTabla.llenar(lista);
    }
}