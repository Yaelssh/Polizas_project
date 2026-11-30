package finalproject;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ClienteControl {

    private final ClientesVista vista;
    private final ClienteDAO dao = new ClienteDAO();
    private final EstadoDAO estadoDAO = new EstadoDAO();
    private final MunicipioDAO municipioDAO = new MunicipioDAO();
    private final ColoniaDAO coloniaDAO = new ColoniaDAO();

    private List<Municipio> todosMunicipios = new ArrayList<>();
    private List<Colonia> todasColonias = new ArrayList<>();
    private Cliente clienteSeleccionado = null;

    public ClienteControl(ClientesVista vista) {
        this.vista = vista;
        eventos();
        cargarCatalogos();
        cargarTabla();
    }

    private void cargarCatalogos() {
        try {
            List<Estado> estados = estadoDAO.read();
            todosMunicipios = municipioDAO.read();
            todasColonias = coloniaDAO.read();

            vista.cmbEstado.removeAllItems();
            for (Estado e : estados) {
                vista.cmbEstado.addItem(e);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar catálogos de domicilio: " + ex.getMessage());
        }
    }

    private void filtrarMunicipios() {
        Estado estado = (Estado) vista.cmbEstado.getSelectedItem();
        vista.cmbMunicipio.removeAllItems();
        if (estado == null) return;

        for (Municipio m : todosMunicipios) {
            if (m.getEstado() != null && m.getEstado().getIdEstado() == estado.getIdEstado()) {
                vista.cmbMunicipio.addItem(m);
            }
        }
    }

    private void filtrarColonias() {
        Municipio municipio = (Municipio) vista.cmbMunicipio.getSelectedItem();
        vista.cmbColonia.removeAllItems();
        vista.txtCodigoPostal.setText("");
        if (municipio == null) return;

        for (Colonia c : todasColonias) {
            if (c.getMunicipio() != null && c.getMunicipio().getIdMunicipio() == municipio.getIdMunicipio()) {
                vista.cmbColonia.addItem(c);
            }
        }
    }

    private void actualizarCodigoPostal() {
        Colonia colonia = (Colonia) vista.cmbColonia.getSelectedItem();
        vista.txtCodigoPostal.setText(colonia != null && colonia.getCodigoPostal() != null ? colonia.getCodigoPostal() : "");
    }

    private void cargarTabla() {
        try {
            vista.actualizarTabla(dao.read());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar clientes: " + ex.getMessage());
        }
    }

    private void limpiar() {
        clienteSeleccionado = null;
        vista.txtIdCliente.setText("");
        vista.txtRfc.setText("");
        vista.txtPrimerNombre.setText("");
        vista.txtSegundoNombre.setText("");
        vista.txtApellidoPaterno.setText("");
        vista.txtApellidoMaterno.setText("");
        vista.txtTelefono.setText("");
        vista.txtCorreo.setText("");
        vista.txtCalle.setText("");
        vista.txtNumExterior.setText("");
        vista.txtNumInterior.setText("");
        if (vista.cmbEstado.getItemCount() > 0) {
            vista.cmbEstado.setSelectedIndex(0);
        }
        vista.tabla.clearSelection();
    }

    private Cliente leerFormulario(int idCliente, int idPersona, int idDomicilio) {
        String primerNombre = vista.txtPrimerNombre.getText().trim();
        String segundoNombre = vista.txtSegundoNombre.getText().trim();
        String apellidoPaterno = vista.txtApellidoPaterno.getText().trim();
        String apellidoMaterno = vista.txtApellidoMaterno.getText().trim();
        String telefono = vista.txtTelefono.getText().trim();
        String correo = vista.txtCorreo.getText().trim();
        String rfc = vista.txtRfc.getText().trim().toUpperCase();
        String calle = vista.txtCalle.getText().trim();
        String numExterior = vista.txtNumExterior.getText().trim();
        String numInterior = vista.txtNumInterior.getText().trim();
        Colonia colonia = (Colonia) vista.cmbColonia.getSelectedItem();

        if (primerNombre.isEmpty() || apellidoPaterno.isEmpty() || rfc.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Primer nombre, apellido paterno y RFC son obligatorios.");
            return null;
        }
        if (colonia == null || calle.isEmpty() || numExterior.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Selecciona una colonia e ingresa calle y número exterior.");
            return null;
        }

        Domicilio domicilio = new Domicilio();
        domicilio.setIdDomicilio(idDomicilio);
        domicilio.setCalle(calle);
        domicilio.setNumExterior(numExterior);
        domicilio.setNumInterior(numInterior);
        domicilio.setColonia(colonia);

        return new Cliente(
                idCliente,
                idPersona,
                primerNombre,
                segundoNombre,
                apellidoPaterno,
                apellidoMaterno,
                telefono,
                correo,
                rfc,
                domicilio
        );
    }

    private void seleccionarUbicacion(Domicilio d) {
        if (d == null || d.getColonia() == null) return;
        Colonia col = d.getColonia();
        Municipio mun = col.getMunicipio();
        Estado est = mun != null ? mun.getEstado() : null;

        if (est != null) {
            for (int i = 0; i < vista.cmbEstado.getItemCount(); i++) {
                if (vista.cmbEstado.getItemAt(i).getIdEstado() == est.getIdEstado()) {
                    vista.cmbEstado.setSelectedIndex(i);
                    break;
                }
            }
        }
        if (mun != null) {
            for (int i = 0; i < vista.cmbMunicipio.getItemCount(); i++) {
                if (vista.cmbMunicipio.getItemAt(i).getIdMunicipio() == mun.getIdMunicipio()) {
                    vista.cmbMunicipio.setSelectedIndex(i);
                    break;
                }
            }
        }
        for (int i = 0; i < vista.cmbColonia.getItemCount(); i++) {
            if (vista.cmbColonia.getItemAt(i).getIdColonia() == col.getIdColonia()) {
                vista.cmbColonia.setSelectedIndex(i);
                break;
            }
        }
    }

    private void eventos() {
        vista.cmbEstado.addActionListener(e -> filtrarMunicipios());
        vista.cmbMunicipio.addActionListener(e -> filtrarColonias());
        vista.cmbColonia.addActionListener(e -> actualizarCodigoPostal());

        vista.btnAgregar.addActionListener(e -> {
            Cliente nuevo = leerFormulario(0, 0, 0);
            if (nuevo == null) return;
            try {
                dao.create(nuevo);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al registrar cliente: " + ex.getMessage());
            }
        });

        vista.btnActualizar.addActionListener(e -> {
            if (clienteSeleccionado == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona un cliente de la tabla.");
                return;
            }
            int idDom = clienteSeleccionado.getDomicilio() != null ? clienteSeleccionado.getDomicilio().getIdDomicilio() : 0;
            Cliente editado = leerFormulario(clienteSeleccionado.getIdCliente(), clienteSeleccionado.getIdPersona(), idDom);
            if (editado == null) return;
            try {
                dao.update(editado);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al actualizar cliente: " + ex.getMessage());
            }
        });

        vista.btnEliminar.addActionListener(e -> {
            if (clienteSeleccionado == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona un cliente de la tabla.");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(vista,
                    "¿Eliminar al cliente " + clienteSeleccionado.getNombreCompleto() + "?",
                    "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;

            try {
                dao.delete(clienteSeleccionado);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "No se puede eliminar (puede tener vehículos o pólizas): " + ex.getMessage());
            }
        });

        vista.btnLimpiar.addActionListener(e -> limpiar());

        vista.tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = vista.tabla.getSelectedRow();
                if (fila >= 0) {
                    clienteSeleccionado = vista.modeloTabla.getCliente(fila);
                    vista.txtIdCliente.setText(String.valueOf(clienteSeleccionado.getIdCliente()));
                    vista.txtRfc.setText(clienteSeleccionado.getRfc());
                    vista.txtPrimerNombre.setText(clienteSeleccionado.getPrimerNombre());
                    vista.txtSegundoNombre.setText(clienteSeleccionado.getSegundoNombre());
                    vista.txtApellidoPaterno.setText(clienteSeleccionado.getApellidoPaterno());
                    vista.txtApellidoMaterno.setText(clienteSeleccionado.getApellidoMaterno());
                    vista.txtTelefono.setText(clienteSeleccionado.getTelefono());
                    vista.txtCorreo.setText(clienteSeleccionado.getCorreo());

                    Domicilio d = clienteSeleccionado.getDomicilio();
                    if (d != null) {
                        vista.txtCalle.setText(d.getCalle());
                        vista.txtNumExterior.setText(d.getNumExterior());
                        vista.txtNumInterior.setText(d.getNumInterior());
                        seleccionarUbicacion(d);
                    }
                }
            }
        });
    }
}