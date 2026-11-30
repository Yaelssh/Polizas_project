package finalproject;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class PolizaControl {

    private final PolizasVista vista;
    private final PolizaDAO dao = new PolizaDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final VehiculoDAO vehiculoDAO = new VehiculoDAO();
    private final AgenciaDAO agenciaDAO = new AgenciaDAO();
    private final AseguradoraDAO aseguradoraDAO = new AseguradoraDAO();
    private final CoberturaDAO coberturaDAO = new CoberturaDAO();
    private final TrabajadorDAO trabajadorDAO = new TrabajadorDAO();

    private List<Vehiculo> todosVehiculos = new ArrayList<>();
    private Poliza polizaSeleccionada = null;

    public PolizaControl(PolizasVista vista) {
        this.vista = vista;
        eventos();
        cargarCatalogos();
        limpiar();
        cargarTabla();
    }

    private void cargarCatalogos() {
        try {
            todosVehiculos = vehiculoDAO.read();

            vista.cmbCliente.removeAllItems();
            for (Cliente c : clienteDAO.read()) {
                vista.cmbCliente.addItem(c);
            }

            vista.cmbAgencia.removeAllItems();
            for (Agencia a : agenciaDAO.read()) {
                vista.cmbAgencia.addItem(a);
            }

            vista.cmbAseguradora.removeAllItems();
            for (Aseguradora ase : aseguradoraDAO.read()) {
                vista.cmbAseguradora.addItem(ase);
            }

            vista.cmbCobertura.removeAllItems();
            for (Cobertura cob : coberturaDAO.read()) {
                vista.cmbCobertura.addItem(cob);
            }

            vista.cmbAgente.removeAllItems();
            for (Agente ag : trabajadorDAO.readAgentes()) {
                vista.cmbAgente.addItem(ag);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar catálogos de póliza: " + ex.getMessage());
        }
    }

    private void filtrarVehiculosPorCliente() {
        Cliente cliente = (Cliente) vista.cmbCliente.getSelectedItem();
        vista.cmbVehiculo.removeAllItems();
        if (cliente == null) return;

        for (Vehiculo v : todosVehiculos) {
            if (v.getCliente() != null && v.getCliente().getIdCliente() == cliente.getIdCliente()) {
                vista.cmbVehiculo.addItem(v);
            }
        }
    }

    private void sugerirPrecioCobertura() {
        if (polizaSeleccionada != null) return;
        Cobertura cob = (Cobertura) vista.cmbCobertura.getSelectedItem();
        if (cob != null) {
            vista.txtPrecio.setText(String.valueOf(cob.getMonto()));
        }
    }

    private void cargarTabla() {
        try {
            vista.actualizarTabla(dao.read());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar pólizas: " + ex.getMessage());
        }
    }

    private void limpiar() {
        polizaSeleccionada = null;
        vista.txtIdPoliza.setText("");
        vista.txtNumPoliza.setText("");
        LocalDate hoy = LocalDate.now();
        vista.txtFechaInicio.setText(hoy.toString());
        vista.txtFechaFin.setText(hoy.plusYears(1).toString());
        vista.cmbEstado.setSelectedItem(EstadoPoliza.ACTIVA);
        if (vista.cmbCliente.getItemCount() > 0) {
            vista.cmbCliente.setSelectedIndex(0);
        }
        sugerirPrecioCobertura();
        vista.tabla.clearSelection();
    }

    private Poliza leerFormulario(int idPoliza) {
        String numPoliza = vista.txtNumPoliza.getText().trim().toUpperCase();
        Cliente cliente = (Cliente) vista.cmbCliente.getSelectedItem();
        Vehiculo vehiculo = (Vehiculo) vista.cmbVehiculo.getSelectedItem();
        Agencia agencia = (Agencia) vista.cmbAgencia.getSelectedItem();
        Aseguradora aseguradora = (Aseguradora) vista.cmbAseguradora.getSelectedItem();
        Cobertura cobertura = (Cobertura) vista.cmbCobertura.getSelectedItem();
        Agente agente = (Agente) vista.cmbAgente.getSelectedItem();
        EstadoPoliza estado = (EstadoPoliza) vista.cmbEstado.getSelectedItem();

        if (numPoliza.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Ingresa el número de póliza.");
            return null;
        }
        if (cliente == null || vehiculo == null) {
            JOptionPane.showMessageDialog(vista, "Selecciona un cliente que tenga al menos un vehículo registrado.");
            return null;
        }
        if (vehiculo.getCliente() == null || vehiculo.getCliente().getIdCliente() != cliente.getIdCliente()) {
            JOptionPane.showMessageDialog(vista, "El vehículo seleccionado no pertenece al cliente indicado.");
            return null;
        }
        if (agencia == null || aseguradora == null || cobertura == null || agente == null || estado == null) {
            JOptionPane.showMessageDialog(vista, "Completa agencia, aseguradora, cobertura, agente y estado.");
            return null;
        }
        if (agente.getRol() != Rol.AGENTE) {
            JOptionPane.showMessageDialog(vista, "Solo un trabajador con rol AGENTE puede emitir pólizas.");
            return null;
        }

        LocalDate fechaInicio;
        LocalDate fechaFin;
        try {
            fechaInicio = LocalDate.parse(vista.txtFechaInicio.getText().trim());
            fechaFin = LocalDate.parse(vista.txtFechaFin.getText().trim());
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(vista, "Usa el formato de fecha AAAA-MM-DD (ej. 2026-11-30).");
            return null;
        }

        if (!fechaFin.isAfter(fechaInicio)) {
            JOptionPane.showMessageDialog(vista, "La fecha de fin debe ser posterior a la fecha de inicio.");
            return null;
        }

        double precio;
        try {
            precio = Double.parseDouble(vista.txtPrecio.getText().trim());
            if (precio <= 0) {
                JOptionPane.showMessageDialog(vista, "El precio debe ser mayor a 0.");
                return null;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Ingresa un precio numérico válido.");
            return null;
        }

        return new Poliza(
                idPoliza,
                numPoliza,
                precio,
                fechaInicio,
                fechaFin,
                estado,
                vehiculo,
                agencia,
                aseguradora,
                cobertura,
                agente
        );
    }

    private void eventos() {
        vista.cmbCliente.addActionListener(e -> filtrarVehiculosPorCliente());
        vista.cmbCobertura.addActionListener(e -> sugerirPrecioCobertura());

        vista.btnAgregar.addActionListener(e -> {
            Poliza nueva = leerFormulario(0);
            if (nueva == null) return;
            try {
                dao.create(nueva);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al emitir póliza: " + ex.getMessage());
            }
        });

        vista.btnActualizar.addActionListener(e -> {
            if (polizaSeleccionada == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona una póliza de la tabla.");
                return;
            }
            Poliza editada = leerFormulario(polizaSeleccionada.getIdPoliza());
            if (editada == null) return;
            try {
                dao.update(editada);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al actualizar póliza: " + ex.getMessage());
            }
        });

        vista.btnEliminar.addActionListener(e -> {
            if (polizaSeleccionada == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona una póliza de la tabla.");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(vista,
                    "¿Eliminar la póliza " + polizaSeleccionada.getNumPoliza() + "?",
                    "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;

            try {
                dao.delete(polizaSeleccionada);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "No se puede eliminar (puede tener pagos o reportes asociados): " + ex.getMessage());
            }
        });

        vista.btnLimpiar.addActionListener(e -> limpiar());

        vista.tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = vista.tabla.getSelectedRow();
                if (fila >= 0) {
                    polizaSeleccionada = vista.modeloTabla.getPoliza(fila);
                    vista.txtIdPoliza.setText(String.valueOf(polizaSeleccionada.getIdPoliza()));
                    vista.txtNumPoliza.setText(polizaSeleccionada.getNumPoliza());
                    vista.txtPrecio.setText(String.valueOf(polizaSeleccionada.getPrecio()));
                    vista.txtFechaInicio.setText(String.valueOf(polizaSeleccionada.getFechaInicio()));
                    vista.txtFechaFin.setText(String.valueOf(polizaSeleccionada.getFechaFin()));
                    vista.cmbEstado.setSelectedItem(polizaSeleccionada.getEstado());

                    if (polizaSeleccionada.getCliente() != null) {
                        vista.cmbCliente.setSelectedItem(polizaSeleccionada.getCliente());
                    }
                    if (polizaSeleccionada.getVehiculo() != null) {
                        vista.cmbVehiculo.setSelectedItem(polizaSeleccionada.getVehiculo());
                    }
                    if (polizaSeleccionada.getAgencia() != null) {
                        vista.cmbAgencia.setSelectedItem(polizaSeleccionada.getAgencia());
                    }
                    if (polizaSeleccionada.getAseguradora() != null) {
                        vista.cmbAseguradora.setSelectedItem(polizaSeleccionada.getAseguradora());
                    }
                    if (polizaSeleccionada.getCobertura() != null) {
                        vista.cmbCobertura.setSelectedItem(polizaSeleccionada.getCobertura());
                    }
                    if (polizaSeleccionada.getAgente() != null) {
                        vista.cmbAgente.setSelectedItem(polizaSeleccionada.getAgente());
                    }
                }
            }
        });
    }
}