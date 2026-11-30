package finalproject;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;

public class PagoControl {

    private final PagosVista vista;
    private final PagoDAO dao = new PagoDAO();
    private final PolizaDAO polizaDAO = new PolizaDAO();
    private Pago pagoSeleccionado = null;

    public PagoControl(PagosVista vista) {
        this.vista = vista;
        eventos();
        cargarPolizas();
        limpiar();
        cargarTabla();
    }

    private void cargarPolizas() {
        try {
            vista.cmbPoliza.removeAllItems();
            for (Poliza p : polizaDAO.read()) {
                vista.cmbPoliza.addItem(p);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar pólizas: " + ex.getMessage());
        }
    }

    private void sugerirMontoPoliza() {
        if (pagoSeleccionado != null) return;
        Poliza p = (Poliza) vista.cmbPoliza.getSelectedItem();
        if (p != null) {
            vista.txtMonto.setText(String.valueOf(p.getPrecio()));
        }
    }

    private void cargarTabla() {
        try {
            vista.actualizarTabla(dao.read());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar pagos: " + ex.getMessage());
        }
    }

    private void limpiar() {
        pagoSeleccionado = null;
        vista.txtIdPago.setText("");
        vista.txtFechaPago.setText(LocalDate.now().toString());
        vista.cmbMetodoPago.setSelectedIndex(0);
        if (vista.cmbPoliza.getItemCount() > 0) {
            vista.cmbPoliza.setSelectedIndex(0);
        }
        sugerirMontoPoliza();
        vista.tabla.clearSelection();
    }

    private Pago leerFormulario(int idPago) {
        Poliza poliza = (Poliza) vista.cmbPoliza.getSelectedItem();
        Object metodoObj = vista.cmbMetodoPago.getEditor().getItem();
        String metodoPago = metodoObj != null ? metodoObj.toString().trim() : "";

        if (poliza == null) {
            JOptionPane.showMessageDialog(vista, "Selecciona una póliza.");
            return null;
        }
        if (metodoPago.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Indica el método de pago.");
            return null;
        }

        double monto;
        try {
            monto = Double.parseDouble(vista.txtMonto.getText().trim());
            if (monto <= 0) {
                JOptionPane.showMessageDialog(vista, "El monto debe ser mayor a 0.");
                return null;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Ingresa un monto numérico válido.");
            return null;
        }

        LocalDate fechaPago;
        try {
            fechaPago = LocalDate.parse(vista.txtFechaPago.getText().trim());
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(vista, "Usa el formato de fecha AAAA-MM-DD.");
            return null;
        }

        return new Pago(idPago, monto, fechaPago, metodoPago, poliza);
    }

    private void eventos() {
        vista.cmbPoliza.addActionListener(e -> sugerirMontoPoliza());

        vista.btnAgregar.addActionListener(e -> {
            Pago nuevo = leerFormulario(0);
            if (nuevo == null) return;
            try {
                dao.create(nuevo);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al registrar pago: " + ex.getMessage());
            }
        });

        vista.btnActualizar.addActionListener(e -> {
            if (pagoSeleccionado == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona un pago de la tabla.");
                return;
            }
            Pago editado = leerFormulario(pagoSeleccionado.getIdPago());
            if (editado == null) return;
            try {
                dao.update(editado);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al actualizar pago: " + ex.getMessage());
            }
        });

        vista.btnEliminar.addActionListener(e -> {
            if (pagoSeleccionado == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona un pago de la tabla.");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(vista,
                    "¿Eliminar el pago #" + pagoSeleccionado.getIdPago() + "?",
                    "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;

            try {
                dao.delete(pagoSeleccionado);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al eliminar pago: " + ex.getMessage());
            }
        });

        vista.btnLimpiar.addActionListener(e -> limpiar());

        vista.tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = vista.tabla.getSelectedRow();
                if (fila >= 0) {
                    pagoSeleccionado = vista.modeloTabla.getPago(fila);
                    vista.txtIdPago.setText(String.valueOf(pagoSeleccionado.getIdPago()));
                    vista.txtMonto.setText(String.valueOf(pagoSeleccionado.getMonto()));
                    vista.txtFechaPago.setText(String.valueOf(pagoSeleccionado.getFechaPago()));
                    vista.cmbMetodoPago.setSelectedItem(pagoSeleccionado.getMetodoPago());
                    if (pagoSeleccionado.getPoliza() != null) {
                        vista.cmbPoliza.setSelectedItem(pagoSeleccionado.getPoliza());
                    }
                }
            }
        });
    }
}