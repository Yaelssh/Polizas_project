package finalproject;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ClienteControl {

    private final ClientesVista vista;
    private final ClienteDAO dao = new ClienteDAO();
    private Cliente seleccionado = null;

    public ClienteControl(ClientesVista vista) {
        this.vista = vista;
        eventos();
        cargarTabla();
    }

    public void cargarTabla() {
        try {
            vista.actualizarTabla(dao.read());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar clientes: " + ex.getMessage());
        }
    }

    private void limpiar() {
        seleccionado = null;
        vista.txtId.setText("");
        vista.txtNombreCompleto.setText("");
        vista.txtEdad.setText("");
        vista.txtRfc.setText("");
        vista.txtTelefono.setText("");
        vista.txtCorreo.setText("");
        vista.tabla.clearSelection();
    }

    private Cliente leerFormulario(int idCliente, int idPersona) {
        String nombre = vista.txtNombreCompleto.getText().trim();
        String edadTxt = vista.txtEdad.getText().trim();
        String rfc = vista.txtRfc.getText().trim().toUpperCase();
        String tel = vista.txtTelefono.getText().trim();
        String correo = vista.txtCorreo.getText().trim();

        if (nombre.isEmpty() || edadTxt.isEmpty() || rfc.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Completa nombre completo, edad y RFC.");
            return null;
        }
        int edad;
        try {
            edad = Integer.parseInt(edadTxt);
            if (edad < 18 || edad > 120) {
                JOptionPane.showMessageDialog(vista, "La edad debe estar entre 18 y 120.");
                return null;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "La edad debe ser un número entero.");
            return null;
        }
        return new Cliente(idCliente, idPersona, nombre, edad, rfc, tel, correo);
    }

    private void eventos() {
        vista.btnAgregar.addActionListener(e -> {
            Cliente c = leerFormulario(0, 0);
            if (c == null) return;
            try {
                dao.create(c);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al guardar cliente: " + ex.getMessage());
            }
        });

        vista.btnActualizar.addActionListener(e -> {
            if (seleccionado == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona un cliente de la tabla.");
                return;
            }
            Cliente c = leerFormulario(seleccionado.getIdCliente(), seleccionado.getIdPersona());
            if (c == null) return;
            try {
                dao.update(c);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al actualizar cliente: " + ex.getMessage());
            }
        });

        vista.btnEliminar.addActionListener(e -> {
            if (seleccionado == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona un cliente de la tabla.");
                return;
            }
            try {
                dao.delete(seleccionado);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "No se puede eliminar (tiene pólizas asociadas): " + ex.getMessage());
            }
        });

        vista.btnLimpiar.addActionListener(e -> limpiar());

        vista.tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = vista.tabla.getSelectedRow();
                if (fila >= 0) {
                    seleccionado = vista.modeloTabla.getCliente(fila);
                    vista.txtId.setText(String.valueOf(seleccionado.getIdCliente()));
                    vista.txtNombreCompleto.setText(seleccionado.getNombreCompleto());
                    vista.txtEdad.setText(String.valueOf(seleccionado.getEdad()));
                    vista.txtRfc.setText(seleccionado.getRfc());
                    vista.txtTelefono.setText(seleccionado.getTelefono());
                    vista.txtCorreo.setText(seleccionado.getCorreo());
                }
            }
        });
    }
}