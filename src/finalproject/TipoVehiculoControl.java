package finalproject;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class TipoVehiculoControl {

    private final TipoVehiculoVista vista;
    private final TipoVehiculoDAO dao = new TipoVehiculoDAO();

    public TipoVehiculoControl(TipoVehiculoVista vista) {
        this.vista = vista;
        eventos();
        cargarTabla();
    }

    private void cargarTabla() {
        try {
            vista.actualizarTabla(dao.read());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar tipos: " + ex.getMessage());
        }
    }

    private void limpiar() {
        vista.txtId.setText("");
        vista.txtTipo.setText("");
        vista.tabla.clearSelection();
    }

    private void eventos() {
        vista.btnAgregar.addActionListener(e -> {
            String tipo = vista.txtTipo.getText().trim();
            if (tipo.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Ingresa el tipo de vehículo.");
                return;
            }
            try {
                dao.create(new TipoVehiculo(0, tipo));
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al guardar: " + ex.getMessage());
            }
        });

        vista.btnActualizar.addActionListener(e -> {
            if (vista.txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Selecciona un tipo de la tabla.");
                return;
            }
            String tipo = vista.txtTipo.getText().trim();
            if (tipo.isEmpty()) return;
            try {
                int id = Integer.parseInt(vista.txtId.getText());
                dao.update(new TipoVehiculo(id, tipo));
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al actualizar: " + ex.getMessage());
            }
        });

        vista.btnEliminar.addActionListener(e -> {
            if (vista.txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Selecciona un tipo de la tabla.");
                return;
            }
            try {
                int id = Integer.parseInt(vista.txtId.getText());
                dao.delete(new TipoVehiculo(id, ""));
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "No se puede eliminar: " + ex.getMessage());
            }
        });

        vista.btnLimpiar.addActionListener(e -> limpiar());

        vista.tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = vista.tabla.getSelectedRow();
                if (fila >= 0) {
                    TipoVehiculo tv = vista.modeloTabla.getTipoVehiculo(fila);
                    vista.txtId.setText(String.valueOf(tv.getIdTipo()));
                    vista.txtTipo.setText(tv.getTipo());
                }
            }
        });
    }
}