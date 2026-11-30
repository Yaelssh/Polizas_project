package finalproject;

import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class PolizasActivasControl {

    private final PolizasActivasVista vista;
    private final PolizasActivasDAO dao = new PolizasActivasDAO();

    public PolizasActivasControl(PolizasActivasVista vista) {
        this.vista = vista;
        eventos();
        cargarDatos();
    }

    public void cargarDatos() {
        try {
            PolizasActivasDAO.ResultadoVista resultado = dao.read();
            vista.modeloTabla.llenar(resultado.getColumnas(), resultado.getFilas());
            aplicarFiltro();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al consultar v_polizas_activas: " + ex.getMessage());
        }
    }

    private void aplicarFiltro() {
        vista.modeloTabla.filtrar(vista.txtBuscar.getText());
        vista.lblTotal.setText("Pólizas activas: " + vista.modeloTabla.getRowCount());
    }

    private void eventos() {
        vista.btnRefrescar.addActionListener(e -> cargarDatos());

        vista.txtBuscar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { aplicarFiltro(); }

            @Override
            public void removeUpdate(DocumentEvent e) { aplicarFiltro(); }

            @Override
            public void changedUpdate(DocumentEvent e) { aplicarFiltro(); }
        });
    }
}