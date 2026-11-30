package finalproject;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;

public class PolizaControl {

    private final PolizasVista vista;
    private final PolizaDAO dao = new PolizaDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final VehiculoDAO vehiculoDAO = new VehiculoDAO();
    private final CoberturaDAO coberturaDAO = new CoberturaDAO();
    private final TrabajadorDAO trabajadorDAO = new TrabajadorDAO();

    public PolizaControl(PolizasVista vista) {
        this.vista = vista;
        eventos();
        cargarCatalogos();
        limpiar();
        cargarTabla();
    }

    public void cargarCatalogos() {
        try {
            Cliente cliSel = (Cliente) vista.cmbCliente.getSelectedItem();
            Vehiculo vehSel = (Vehiculo) vista.cmbVehiculo.getSelectedItem();
            Cobertura cobSel = (Cobertura) vista.cmbCobertura.getSelectedItem();
            Agente agSel = (Agente) vista.cmbAgente.getSelectedItem();

            vista.cmbCliente.removeAllItems();
            for (Cliente c : clienteDAO.read()) vista.cmbCliente.addItem(c);

            vista.cmbVehiculo.removeAllItems();
            for (Vehiculo v : vehiculoDAO.read()) vista.cmbVehiculo.addItem(v);

            vista.cmbCobertura.removeAllItems();
            for (Cobertura cob : coberturaDAO.read()) vista.cmbCobertura.addItem(cob);

            vista.cmbAgente.removeAllItems();
            vista.cmbAgente.addItem(new Agente(0, 0, "", "", "", "", null));
            for (Agente ag : trabajadorDAO.readAgentes()) vista.cmbAgente.addItem(ag);

            if (cliSel != null) vista.cmbCliente.setSelectedItem(cliSel);
            if (vehSel != null) vista.cmbVehiculo.setSelectedItem(vehSel);
            if (cobSel != null) vista.cmbCobertura.setSelectedItem(cobSel);
            if (agSel != null) vista.cmbAgente.setSelectedItem(agSel);

            mostrarDatosCliente();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar catálogos: " + ex.getMessage());
        }
    }

    private void mostrarDatosCliente() {
        Cliente c = (Cliente) vista.cmbCliente.getSelectedItem();
        if (c != null) {
            vista.txtDatosCliente.setText("Edad: " + c.getEdad() + " | RFC: " + c.getRfc() + " | Tel: " + c.getTelefono());
        } else {
            vista.txtDatosCliente.setText("");
        }
    }

    private void sugerirPrecio() {
        if (!vista.txtId.getText().isEmpty()) return;
        Cobertura cob = (Cobertura) vista.cmbCobertura.getSelectedItem();
        if (cob != null) {
            vista.txtPrecio.setText(String.valueOf(cob.getMonto()));
        }
    }

    public void cargarTabla() {
        try {
            vista.actualizarTabla(dao.read());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar pólizas: " + ex.getMessage());
        }
    }

    private void limpiar() {
        vista.txtId.setText("");
        vista.txtNumPoliza.setText("");
        vista.txtPlacas.setText("");
        vista.txtAseguradora.setText("");
        LocalDate hoy = LocalDate.now();
        vista.txtFechaInicio.setText(hoy.toString());
        vista.txtFechaFin.setText(hoy.plusYears(1).toString());
        vista.cmbEstado.setSelectedItem(EstadoPoliza.ACTIVA);
        if (vista.cmbCliente.getItemCount() > 0) vista.cmbCliente.setSelectedIndex(0);
        if (vista.cmbVehiculo.getItemCount() > 0) vista.cmbVehiculo.setSelectedIndex(0);
        if (vista.cmbCobertura.getItemCount() > 0) vista.cmbCobertura.setSelectedIndex(0);
        if (vista.cmbAgente.getItemCount() > 0) vista.cmbAgente.setSelectedIndex(0);
        mostrarDatosCliente();
        sugerirPrecio();
        vista.tabla.clearSelection();
    }

    private Poliza leerFormulario(int id) {
        String numPoliza = vista.txtNumPoliza.getText().trim().toUpperCase();
        String placas = vista.txtPlacas.getText().trim().toUpperCase();
        String nomAseg = vista.txtAseguradora.getText().trim();
        Cliente cliente = (Cliente) vista.cmbCliente.getSelectedItem();
        Vehiculo vehiculo = (Vehiculo) vista.cmbVehiculo.getSelectedItem();
        Cobertura cobertura = (Cobertura) vista.cmbCobertura.getSelectedItem();
        Agente agente = (Agente) vista.cmbAgente.getSelectedItem();
        EstadoPoliza estado = (EstadoPoliza) vista.cmbEstado.getSelectedItem();

        if (numPoliza.isEmpty() || placas.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Ingresa el número de póliza y las placas del vehículo.");
            return null;
        }
        if (cliente == null || vehiculo == null || cobertura == null) {
            JOptionPane.showMessageDialog(vista, "Registra y selecciona cliente, vehículo y cobertura.");
            return null;
        }

        LocalDate inicio, fin;
        try {
            inicio = LocalDate.parse(vista.txtFechaInicio.getText().trim());
            fin = LocalDate.parse(vista.txtFechaFin.getText().trim());
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(vista, "Usa formato de fecha AAAA-MM-DD.");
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

        Aseguradora aseguradora = nomAseg.isEmpty() ? null : new Aseguradora(0, nomAseg, "", "", "");
        return new Poliza(id, numPoliza, placas, precio, inicio, fin, estado, cliente, vehiculo, cobertura, aseguradora, agente);
    }

    private void eventos() {
        vista.cmbCliente.addActionListener(e -> mostrarDatosCliente());
        vista.cmbCobertura.addActionListener(e -> sugerirPrecio());

        vista.btnAgregar.addActionListener(e -> {
            Poliza p = leerFormulario(0);
            if (p == null) return;
            try {
                dao.create(p);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al guardar póliza: " + ex.getMessage());
            }
        });

        vista.btnActualizar.addActionListener(e -> {
            if (vista.txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Selecciona una póliza de la tabla.");
                return;
            }
            Poliza p = leerFormulario(Integer.parseInt(vista.txtId.getText()));
            if (p == null) return;
            try {
                dao.update(p);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al actualizar póliza: " + ex.getMessage());
            }
        });

        vista.btnEliminar.addActionListener(e -> {
            if (vista.txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Selecciona una póliza de la tabla.");
                return;
            }
            try {
                dao.delete(new Poliza(Integer.parseInt(vista.txtId.getText()), "", "", 0, null, null, null, null, null, null, null, null));
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al eliminar póliza: " + ex.getMessage());
            }
        });

        vista.btnLimpiar.addActionListener(e -> limpiar());

        vista.tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = vista.tabla.getSelectedRow();
                if (fila >= 0) {
                    Poliza p = vista.modeloTabla.getPoliza(fila);
                    vista.txtId.setText(String.valueOf(p.getIdPoliza()));
                    vista.txtNumPoliza.setText(p.getNumPoliza());
                    vista.txtPlacas.setText(p.getPlacas());
                    vista.txtAseguradora.setText(p.getAseguradora() != null ? p.getAseguradora().getNombre() : "");
                    vista.txtFechaInicio.setText(String.valueOf(p.getFechaInicio()));
                    vista.txtFechaFin.setText(String.valueOf(p.getFechaFin()));
                    vista.txtPrecio.setText(String.valueOf(p.getPrecio()));
                    vista.cmbEstado.setSelectedItem(p.getEstado());
                    vista.cmbCliente.setSelectedItem(p.getCliente());
                    vista.cmbVehiculo.setSelectedItem(p.getVehiculo());
                    vista.cmbCobertura.setSelectedItem(p.getCobertura());
                    if (p.getAgente() != null) vista.cmbAgente.setSelectedItem(p.getAgente());
                    else vista.cmbAgente.setSelectedIndex(0);
                    mostrarDatosCliente();
                }
            }
        });
    }
}