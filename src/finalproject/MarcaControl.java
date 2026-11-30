package finalproject;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class MarcaControl {

    private final MarcaVista vista;
    private final MarcaDAO dao = new MarcaDAO();

    public MarcaControl(MarcaVista vista) {
        this.vista = vista;
        eventos();
        cargarTabla();
    }

    private void cargarTabla() {
        try {
            vista.actualizarTabla(dao.read());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar marcas: " + ex.getMessage());
        }
    }

    private void limpiar() {
        vista.txtId.setText("");
        vista.txtNombre.setText("");
        vista.tabla.clearSelection();
    }

    private void eventos() {
        vista.btnAgregar.addActionListener(e -> {
            String nombre = vista.txtNombre.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Ingresa el nombre de la marca.");
                return;
            }
            try {
                dao.create(new Marca(0, nombre));
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al guardar: " + ex.getMessage());
            }
        });

        vista.btnActualizar.addActionListener(e -> {
            if (vista.txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Selecciona una marca de la tabla.");
                return;
            }
            String nombre = vista.txtNombre.getText().trim();
            if (nombre.isEmpty()) return;
            try {
                int id = Integer.parseInt(vista.txtId.getText());
                dao.update(new Marca(id, nombre));
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al actualizar: " + ex.getMessage());
            }
        });

        vista.btnEliminar.addActionListener(e -> {
            if (vista.txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Selecciona una marca de la tabla.");
                return;
            }
            try {
                int id = Integer.parseInt(vista.txtId.getText());
                dao.delete(new Marca(id, ""));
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
                    Marca m = vista.modeloTabla.getMarca(fila);
                    vista.txtId.setText(String.valueOf(m.getIdMarca()));
                    vista.txtNombre.setText(m.getNombreMarca());
                }
            }
        });
    }
}