package finalproject;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class TrabajadorControl {

    private final TrabajadoresVista vista;
    private final TrabajadorDAO dao = new TrabajadorDAO();
    private Trabajador seleccionado = null;

    public TrabajadorControl(TrabajadoresVista vista) {
        this.vista = vista;
        eventos();
        cargarTabla();
    }

    public void cargarTabla() {
        try {
            vista.actualizarTabla(dao.read());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar trabajadores: " + ex.getMessage());
        }
    }

    private void limpiar() {
        seleccionado = null;
        vista.txtId.setText("");
        vista.txtNombreCompleto.setText("");
        vista.txtNumColaborador.setText("");
        vista.txtAgencia.setText("");
        vista.txtTelefono.setText("");
        vista.txtCorreo.setText("");
        vista.cmbRol.setSelectedIndex(0);
        vista.tabla.clearSelection();
    }

    private Trabajador leerFormulario(int idTrabajador, int idPersona) {
        String nombre = vista.txtNombreCompleto.getText().trim();
        String numCol = vista.txtNumColaborador.getText().trim().toUpperCase();
        String nomAgencia = vista.txtAgencia.getText().trim();
        String tel = vista.txtTelefono.getText().trim();
        String correo = vista.txtCorreo.getText().trim();
        Rol rol = (Rol) vista.cmbRol.getSelectedItem();

        if (nombre.isEmpty() || numCol.isEmpty() || nomAgencia.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Completa nombre, número de colaborador y agencia.");
            return null;
        }

        Agencia agencia = new Agencia(0, nomAgencia, "", "", "", "");
        if (rol == Rol.ADMIN) {
            return new Admin(idTrabajador, idPersona, nombre, tel, correo, numCol, agencia);
        } else if (rol == Rol.VENDEDOR) {
            return new Vendedor(idTrabajador, idPersona, nombre, tel, correo, numCol, agencia);
        }
        return new Agente(idTrabajador, idPersona, nombre, tel, correo, numCol, agencia);
    }

    private void eventos() {
        vista.btnAgregar.addActionListener(e -> {
            Trabajador t = leerFormulario(0, 0);
            if (t == null) return;
            try {
                dao.create(t);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al guardar trabajador: " + ex.getMessage());
            }
        });

        vista.btnActualizar.addActionListener(e -> {
            if (seleccionado == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona un trabajador de la tabla.");
                return;
            }
            Trabajador t = leerFormulario(seleccionado.getIdTrabajador(), seleccionado.getIdPersona());
            if (t == null) return;
            try {
                dao.update(t);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al actualizar trabajador: " + ex.getMessage());
            }
        });

        vista.btnEliminar.addActionListener(e -> {
            if (seleccionado == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona un trabajador de la tabla.");
                return;
            }
            try {
                dao.delete(seleccionado);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "No se puede eliminar (tiene pólizas asignadas): " + ex.getMessage());
            }
        });

        vista.btnLimpiar.addActionListener(e -> limpiar());

        vista.tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = vista.tabla.getSelectedRow();
                if (fila >= 0) {
                    seleccionado = vista.modeloTabla.getTrabajador(fila);
                    vista.txtId.setText(String.valueOf(seleccionado.getIdTrabajador()));
                    vista.txtNombreCompleto.setText(seleccionado.getNombreCompleto());
                    vista.txtNumColaborador.setText(seleccionado.getNumColaborador());
                    vista.cmbRol.setSelectedItem(seleccionado.getRol());
                    vista.txtAgencia.setText(seleccionado.getAgencia() != null ? seleccionado.getAgencia().getNombre() : "");
                    vista.txtTelefono.setText(seleccionado.getTelefono());
                    vista.txtCorreo.setText(seleccionado.getCorreo());
                }
            }
        });
    }
}