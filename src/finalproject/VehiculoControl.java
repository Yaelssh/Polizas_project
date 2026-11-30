package finalproject;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class VehiculoControl {

    private final VehiculosVista vista;
    private final VehiculoDAO dao = new VehiculoDAO();

    public VehiculoControl(VehiculosVista vista) {
        this.vista = vista;
        eventos();
        cargarTabla();
    }

    public void cargarTabla() {
        try {
            vista.actualizarTabla(dao.read());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar vehículos: " + ex.getMessage());
        }
    }

    private void limpiar() {
        vista.txtId.setText("");
        vista.txtTipo.setText("");
        vista.txtMarca.setText("");
        vista.txtModelo.setText("");
        vista.tabla.clearSelection();
    }

    private Vehiculo leerFormulario(int id) {
        String tipo = vista.txtTipo.getText().trim();
        String marca = vista.txtMarca.getText().trim();
        String modelo = vista.txtModelo.getText().trim();

        if (tipo.isEmpty() || marca.isEmpty() || modelo.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Completa tipo, marca y modelo.");
            return null;
        }
        return new Vehiculo(id, new TipoVehiculo(0, tipo), new Modelo(0, modelo, new Marca(0, marca)));
    }

    private void eventos() {
        vista.btnAgregar.addActionListener(e -> {
            Vehiculo v = leerFormulario(0);
            if (v == null) return;
            try {
                dao.create(v);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al guardar vehículo: " + ex.getMessage());
            }
        });

        vista.btnActualizar.addActionListener(e -> {
            if (vista.txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Selecciona un vehículo de la tabla.");
                return;
            }
            Vehiculo v = leerFormulario(Integer.parseInt(vista.txtId.getText()));
            if (v == null) return;
            try {
                dao.update(v);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al actualizar vehículo: " + ex.getMessage());
            }
        });

        vista.btnEliminar.addActionListener(e -> {
            if (vista.txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Selecciona un vehículo de la tabla.");
                return;
            }
            try {
                dao.delete(new Vehiculo(Integer.parseInt(vista.txtId.getText()), null, null));
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "No se puede eliminar (está asignado a una póliza): " + ex.getMessage());
            }
        });

        vista.btnLimpiar.addActionListener(e -> limpiar());

        vista.tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = vista.tabla.getSelectedRow();
                if (fila >= 0) {
                    Vehiculo v = vista.modeloTabla.getVehiculo(fila);
                    vista.txtId.setText(String.valueOf(v.getIdVehiculo()));
                    vista.txtTipo.setText(v.getTipoVehiculo() != null ? v.getTipoVehiculo().getTipo() : "");
                    if (v.getModelo() != null) {
                        vista.txtModelo.setText(v.getModelo().getNombreModelo());
                        if (v.getModelo().getMarca() != null) {
                            vista.txtMarca.setText(v.getModelo().getMarca().getNombreMarca());
                        }
                    }
                }
            }
        });
    }
}