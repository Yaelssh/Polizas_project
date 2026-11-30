package finalproject;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class AgenciaControl {

    private final AgenciaVista vista;
    private final AgenciaDAO dao = new AgenciaDAO();

    public AgenciaControl(AgenciaVista vista) {
        this.vista = vista;
        eventos();
        cargarTabla();
    }

    private void cargarTabla() {
        try {
            vista.actualizarTabla(dao.read());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar agencias: " + ex.getMessage());
        }
    }

    private void limpiar() {
        vista.txtId.setText("");
        vista.txtNombre.setText("");
        vista.txtRfc.setText("");
        vista.txtCorreo.setText("");
        vista.txtTelefono.setText("");
        vista.txtUbicacion.setText("");
        vista.tabla.clearSelection();
    }

    private Agencia leerFormulario(int id) {
        return new Agencia(
                id,
                vista.txtNombre.getText().trim(),
                vista.txtRfc.getText().trim().toUpperCase(),
                vista.txtCorreo.getText().trim(),
                vista.txtTelefono.getText().trim(),
                vista.txtUbicacion.getText().trim()
        );
    }

    private void eventos() {
        vista.btnAgregar.addActionListener(e -> {
            if (vista.txtNombre.getText().trim().isEmpty() || vista.txtRfc.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Ingresa al menos el nombre y el RFC.");
                return;
            }
            try {
                dao.create(leerFormulario(0));
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al guardar: " + ex.getMessage());
            }
        });

        vista.btnActualizar.addActionListener(e -> {
            if (vista.txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Selecciona una agencia de la tabla.");
                return;
            }
            if (vista.txtNombre.getText().trim().isEmpty() || vista.txtRfc.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Ingresa al menos el nombre y el RFC.");
                return;
            }
            try {
                int id = Integer.parseInt(vista.txtId.getText());
                dao.update(leerFormulario(id));
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al actualizar: " + ex.getMessage());
            }
        });

        vista.btnEliminar.addActionListener(e -> {
            if (vista.txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Selecciona una agencia de la tabla.");
                return;
            }
            try {
                int id = Integer.parseInt(vista.txtId.getText());
                dao.delete(new Agencia(id, "", "", "", "", ""));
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
                    Agencia a = vista.modeloTabla.getAgencia(fila);
                    vista.txtId.setText(String.valueOf(a.getIdAgencia()));
                    vista.txtNombre.setText(a.getNombre());
                    vista.txtRfc.setText(a.getRfc());
                    vista.txtCorreo.setText(a.getCorreo());
                    vista.txtTelefono.setText(a.getTelefono());
                    vista.txtUbicacion.setText(a.getUbicacion());
                }
            }
        });
    }
}