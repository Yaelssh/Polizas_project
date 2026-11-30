package finalproject;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ModeloControl {

    private final ModeloVista vista;
    private final ModeloDAO dao = new ModeloDAO();
    private final MarcaDAO marcaDAO = new MarcaDAO();

    public ModeloControl(ModeloVista vista) {
        this.vista = vista;
        eventos();
        cargarDatos();
    }

    private void cargarDatos() {
        try {
            vista.actualizarMarcas(marcaDAO.read());
            vista.actualizarTabla(dao.read());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar modelos: " + ex.getMessage());
        }
    }

    private void limpiar() {
        vista.txtId.setText("");
        vista.txtNombre.setText("");
        vista.tabla.clearSelection();
    }

    private void eventos() {
        vista.btnAgregar.addActionListener(e -> {
            Marca marca = (Marca) vista.cmbMarca.getSelectedItem();
            String nombre = vista.txtNombre.getText().trim();
            if (marca == null || nombre.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Selecciona una marca e ingresa el modelo.");
                return;
            }
            try {
                dao.create(new Modelo(0, nombre, marca));
                limpiar();
                cargarDatos();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al guardar: " + ex.getMessage());
            }
        });

        vista.btnActualizar.addActionListener(e -> {
            if (vista.txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Selecciona un modelo de la tabla.");
                return;
            }
            Marca marca = (Marca) vista.cmbMarca.getSelectedItem();
            String nombre = vista.txtNombre.getText().trim();
            if (marca == null || nombre.isEmpty()) return;
            try {
                int id = Integer.parseInt(vista.txtId.getText());
                dao.update(new Modelo(id, nombre, marca));
                limpiar();
                cargarDatos();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al actualizar: " + ex.getMessage());
            }
        });

        vista.btnEliminar.addActionListener(e -> {
            if (vista.txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Selecciona un modelo de la tabla.");
                return;
            }
            try {
                int id = Integer.parseInt(vista.txtId.getText());
                dao.delete(new Modelo(id, "", null));
                limpiar();
                cargarDatos();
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
                    Modelo mo = vista.modeloTabla.getModelo(fila);
                    vista.txtId.setText(String.valueOf(mo.getIdModelo()));
                    vista.txtNombre.setText(mo.getNombreModelo());
                    vista.cmbMarca.setSelectedItem(mo.getMarca());
                }
            }
        });
    }
}