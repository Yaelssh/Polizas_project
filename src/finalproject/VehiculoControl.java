package finalproject;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class VehiculoControl {

    private final VehiculosVista vista;
    private final VehiculoDAO dao = new VehiculoDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final MarcaDAO marcaDAO = new MarcaDAO();
    private final ModeloDAO modeloDAO = new ModeloDAO();
    private final TipoVehiculoDAO tipoDAO = new TipoVehiculoDAO();

    private List<Modelo> todosModelos = new ArrayList<>();
    private Vehiculo vehiculoSeleccionado = null;

    public VehiculoControl(VehiculosVista vista) {
        this.vista = vista;
        eventos();
        cargarCatalogos();
        cargarTabla();
    }

    private void cargarCatalogos() {
        try {
            vista.cmbCliente.removeAllItems();
            for (Cliente c : clienteDAO.read()) {
                vista.cmbCliente.addItem(c);
            }

            todosModelos = modeloDAO.read();
            vista.cmbMarca.removeAllItems();
            for (Marca m : marcaDAO.read()) {
                vista.cmbMarca.addItem(m);
            }

            vista.cmbTipoVehiculo.removeAllItems();
            for (TipoVehiculo tv : tipoDAO.read()) {
                vista.cmbTipoVehiculo.addItem(tv);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar catálogos de vehículos: " + ex.getMessage());
        }
    }

    private void filtrarModelos() {
        Marca marca = (Marca) vista.cmbMarca.getSelectedItem();
        vista.cmbModelo.removeAllItems();
        if (marca == null) return;

        for (Modelo mo : todosModelos) {
            if (mo.getMarca() != null && mo.getMarca().getIdMarca() == marca.getIdMarca()) {
                vista.cmbModelo.addItem(mo);
            }
        }
    }

    private void cargarTabla() {
        try {
            if (vista.chkFiltrarCliente.isSelected()) {
                Cliente cliente = (Cliente) vista.cmbCliente.getSelectedItem();
                if (cliente != null) {
                    vista.actualizarTabla(dao.readByCliente(cliente.getIdCliente()));
                    return;
                }
            }
            vista.actualizarTabla(dao.read());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar vehículos: " + ex.getMessage());
        }
    }

    private void limpiar() {
        vehiculoSeleccionado = null;
        vista.txtIdVehiculo.setText("");
        vista.txtPlacas.setText("");
        vista.txtNumeroSerie.setText("");
        vista.txtAnio.setText("");
        if (vista.cmbMarca.getItemCount() > 0) {
            vista.cmbMarca.setSelectedIndex(0);
        }
        if (vista.cmbTipoVehiculo.getItemCount() > 0) {
            vista.cmbTipoVehiculo.setSelectedIndex(0);
        }
        vista.tabla.clearSelection();
    }

    private Vehiculo leerFormulario(int idVehiculo) {
        Cliente cliente = (Cliente) vista.cmbCliente.getSelectedItem();
        String placas = vista.txtPlacas.getText().trim().toUpperCase();
        String numeroSerie = vista.txtNumeroSerie.getText().trim().toUpperCase();
        Modelo modelo = (Modelo) vista.cmbModelo.getSelectedItem();
        TipoVehiculo tipo = (TipoVehiculo) vista.cmbTipoVehiculo.getSelectedItem();
        String anioTexto = vista.txtAnio.getText().trim();

        if (cliente == null) {
            JOptionPane.showMessageDialog(vista, "Selecciona el cliente propietario.");
            return null;
        }
        if (placas.isEmpty() || numeroSerie.isEmpty() || anioTexto.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Placas, número de serie y año son obligatorios.");
            return null;
        }
        if (modelo == null || tipo == null) {
            JOptionPane.showMessageDialog(vista, "Selecciona marca, modelo y tipo de vehículo.");
            return null;
        }

        int anio;
        int anioMaximo = Year.now().getValue() + 1;
        try {
            anio = Integer.parseInt(anioTexto);
            if (anio < 1950 || anio > anioMaximo) {
                JOptionPane.showMessageDialog(vista, "Ingresa un año válido (1950 - " + anioMaximo + ").");
                return null;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "El año debe ser un número entero.");
            return null;
        }

        return new Vehiculo(idVehiculo, placas, numeroSerie, anio, cliente, modelo, tipo);
    }

    private void eventos() {
        vista.cmbMarca.addActionListener(e -> filtrarModelos());

        vista.cmbCliente.addActionListener(e -> {
            if (vista.chkFiltrarCliente.isSelected()) {
                cargarTabla();
            }
        });

        vista.chkFiltrarCliente.addActionListener(e -> cargarTabla());

        vista.btnAgregar.addActionListener(e -> {
            Vehiculo nuevo = leerFormulario(0);
            if (nuevo == null) return;
            try {
                dao.create(nuevo);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al registrar vehículo: " + ex.getMessage());
            }
        });

        vista.btnActualizar.addActionListener(e -> {
            if (vehiculoSeleccionado == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona un vehículo de la tabla.");
                return;
            }
            Vehiculo editado = leerFormulario(vehiculoSeleccionado.getIdVehiculo());
            if (editado == null) return;
            try {
                dao.update(editado);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al actualizar vehículo: " + ex.getMessage());
            }
        });

        vista.btnEliminar.addActionListener(e -> {
            if (vehiculoSeleccionado == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona un vehículo de la tabla.");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(vista,
                    "¿Eliminar el vehículo con placas " + vehiculoSeleccionado.getPlacas() + "?",
                    "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;

            try {
                dao.delete(vehiculoSeleccionado);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "No se puede eliminar (puede tener pólizas asociadas): " + ex.getMessage());
            }
        });

        vista.btnLimpiar.addActionListener(e -> limpiar());

        vista.tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = vista.tabla.getSelectedRow();
                if (fila >= 0) {
                    vehiculoSeleccionado = vista.modeloTabla.getVehiculo(fila);
                    vista.txtIdVehiculo.setText(String.valueOf(vehiculoSeleccionado.getIdVehiculo()));
                    vista.txtPlacas.setText(vehiculoSeleccionado.getPlacas());
                    vista.txtNumeroSerie.setText(vehiculoSeleccionado.getNumeroSerie());
                    vista.txtAnio.setText(String.valueOf(vehiculoSeleccionado.getAnio()));

                    if (vehiculoSeleccionado.getCliente() != null) {
                        vista.cmbCliente.setSelectedItem(vehiculoSeleccionado.getCliente());
                    }
                    if (vehiculoSeleccionado.getModelo() != null) {
                        vista.cmbMarca.setSelectedItem(vehiculoSeleccionado.getModelo().getMarca());
                        vista.cmbModelo.setSelectedItem(vehiculoSeleccionado.getModelo());
                    }
                    if (vehiculoSeleccionado.getTipoVehiculo() != null) {
                        vista.cmbTipoVehiculo.setSelectedItem(vehiculoSeleccionado.getTipoVehiculo());
                    }
                }
            }
        });
    }
}