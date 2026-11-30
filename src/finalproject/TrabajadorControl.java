package finalproject;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class TrabajadorControl {

    private final TrabajadoresVista vista;
    private final TrabajadorDAO dao = new TrabajadorDAO();
    private final AgenciaDAO agenciaDAO = new AgenciaDAO();
    private Trabajador trabajadorSeleccionado = null;

    public TrabajadorControl(TrabajadoresVista vista) {
        this.vista = vista;
        eventos();
        cargarAgencias();
        cargarTabla();
    }

    private void cargarAgencias() {
        try {
            vista.actualizarAgencias(agenciaDAO.read());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar agencias: " + ex.getMessage());
        }
    }

    private void cargarTabla() {
        try {
            vista.actualizarTabla(dao.read());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar trabajadores: " + ex.getMessage());
        }
    }

    private void limpiar() {
        trabajadorSeleccionado = null;
        vista.txtIdTrabajador.setText("");
        vista.txtNumColaborador.setText("");
        vista.txtPrimerNombre.setText("");
        vista.txtSegundoNombre.setText("");
        vista.txtApellidoPaterno.setText("");
        vista.txtApellidoMaterno.setText("");
        vista.txtTelefono.setText("");
        vista.txtCorreo.setText("");
        vista.cmbRol.setSelectedIndex(0);
        if (vista.cmbAgencia.getItemCount() > 0) {
            vista.cmbAgencia.setSelectedIndex(0);
        }
        vista.tabla.clearSelection();
    }

    private Trabajador leerFormulario(int idTrabajador, int idPersona) {
        String numColaborador = vista.txtNumColaborador.getText().trim();
        Rol rol = (Rol) vista.cmbRol.getSelectedItem();
        Agencia agencia = (Agencia) vista.cmbAgencia.getSelectedItem();
        String primerNombre = vista.txtPrimerNombre.getText().trim();
        String segundoNombre = vista.txtSegundoNombre.getText().trim();
        String apellidoPaterno = vista.txtApellidoPaterno.getText().trim();
        String apellidoMaterno = vista.txtApellidoMaterno.getText().trim();
        String telefono = vista.txtTelefono.getText().trim();
        String correo = vista.txtCorreo.getText().trim();

        if (numColaborador.isEmpty() || primerNombre.isEmpty() || apellidoPaterno.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Número de colaborador, primer nombre y apellido paterno son obligatorios.");
            return null;
        }
        if (rol == null || agencia == null) {
            JOptionPane.showMessageDialog(vista, "Selecciona el puesto y la agencia.");
            return null;
        }

        switch (rol) {
            case ADMIN:
                return new Admin(idTrabajador, idPersona, primerNombre, segundoNombre,
                        apellidoPaterno, apellidoMaterno, telefono, correo, numColaborador, agencia);
            case AGENTE:
                return new Agente(idTrabajador, idPersona, primerNombre, segundoNombre,
                        apellidoPaterno, apellidoMaterno, telefono, correo, numColaborador, agencia);
            case VENDEDOR:
                return new Vendedor(idTrabajador, idPersona, primerNombre, segundoNombre,
                        apellidoPaterno, apellidoMaterno, telefono, correo, numColaborador, agencia);
            default:
                return null;
        }
    }

    private void eventos() {
        vista.btnAgregar.addActionListener(e -> {
            Trabajador nuevo = leerFormulario(0, 0);
            if (nuevo == null) return;
            try {
                dao.create(nuevo);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al registrar trabajador: " + ex.getMessage());
            }
        });

        vista.btnActualizar.addActionListener(e -> {
            if (trabajadorSeleccionado == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona un trabajador de la tabla.");
                return;
            }
            Trabajador editado = leerFormulario(trabajadorSeleccionado.getIdTrabajador(), trabajadorSeleccionado.getIdPersona());
            if (editado == null) return;
            try {
                dao.update(editado);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al actualizar trabajador: " + ex.getMessage());
            }
        });

        vista.btnEliminar.addActionListener(e -> {
            if (trabajadorSeleccionado == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona un trabajador de la tabla.");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(vista,
                    "¿Eliminar al trabajador " + trabajadorSeleccionado.getNombreCompleto() + "?",
                    "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;

            try {
                dao.delete(trabajadorSeleccionado);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "No se puede eliminar (puede tener pólizas asignadas): " + ex.getMessage());
            }
        });

        vista.btnLimpiar.addActionListener(e -> limpiar());

        vista.tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = vista.tabla.getSelectedRow();
                if (fila >= 0) {
                    trabajadorSeleccionado = vista.modeloTabla.getTrabajador(fila);
                    vista.txtIdTrabajador.setText(String.valueOf(trabajadorSeleccionado.getIdTrabajador()));
                    vista.txtNumColaborador.setText(trabajadorSeleccionado.getNumColaborador());
                    vista.cmbRol.setSelectedItem(trabajadorSeleccionado.getRol());
                    vista.cmbAgencia.setSelectedItem(trabajadorSeleccionado.getAgencia());
                    vista.txtPrimerNombre.setText(trabajadorSeleccionado.getPrimerNombre());
                    vista.txtSegundoNombre.setText(trabajadorSeleccionado.getSegundoNombre());
                    vista.txtApellidoPaterno.setText(trabajadorSeleccionado.getApellidoPaterno());
                    vista.txtApellidoMaterno.setText(trabajadorSeleccionado.getApellidoMaterno());
                    vista.txtTelefono.setText(trabajadorSeleccionado.getTelefono());
                    vista.txtCorreo.setText(trabajadorSeleccionado.getCorreo());
                }
            }
        });
    }
}