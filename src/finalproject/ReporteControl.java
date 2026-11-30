package finalproject;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;

public class ReporteControl {

    private final ReportesVista vista;
    private final ReporteDAO dao = new ReporteDAO();
    private final PolizaDAO polizaDAO = new PolizaDAO();
    private Reporte reporteSeleccionado = null;

    public ReporteControl(ReportesVista vista) {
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

    private void cargarTabla() {
        try {
            vista.actualizarTabla(dao.read());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar reportes: " + ex.getMessage());
        }
    }

    private void limpiar() {
        reporteSeleccionado = null;
        vista.txtIdReporte.setText("");
        vista.txtFechaReporte.setText(LocalDate.now().toString());
        vista.cmbEstadoReporte.setSelectedIndex(0);
        vista.txtDescripcion.setText("");
        if (vista.cmbPoliza.getItemCount() > 0) {
            vista.cmbPoliza.setSelectedIndex(0);
        }
        vista.tabla.clearSelection();
    }

    private Reporte leerFormulario(int idReporte) {
        Poliza poliza = (Poliza) vista.cmbPoliza.getSelectedItem();
        Object estadoObj = vista.cmbEstadoReporte.getEditor().getItem();
        String estadoReporte = estadoObj != null ? estadoObj.toString().trim() : "";
        String descripcion = vista.txtDescripcion.getText().trim();

        if (poliza == null) {
            JOptionPane.showMessageDialog(vista, "Selecciona una póliza.");
            return null;
        }
        if (estadoReporte.isEmpty() || descripcion.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Completa el estado y la descripción del reporte.");
            return null;
        }

        LocalDate fechaReporte;
        try {
            fechaReporte = LocalDate.parse(vista.txtFechaReporte.getText().trim());
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(vista, "Usa el formato de fecha AAAA-MM-DD.");
            return null;
        }

        return new Reporte(idReporte, descripcion, fechaReporte, estadoReporte, poliza);
    }

    private void eventos() {
        vista.btnAgregar.addActionListener(e -> {
            Reporte nuevo = leerFormulario(0);
            if (nuevo == null) return;
            try {
                dao.create(nuevo);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al registrar reporte: " + ex.getMessage());
            }
        });

        vista.btnActualizar.addActionListener(e -> {
            if (reporteSeleccionado == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona un reporte de la tabla.");
                return;
            }
            Reporte editado = leerFormulario(reporteSeleccionado.getIdReporte());
            if (editado == null) return;
            try {
                dao.update(editado);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al actualizar reporte: " + ex.getMessage());
            }
        });

        vista.btnEliminar.addActionListener(e -> {
            if (reporteSeleccionado == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona un reporte de la tabla.");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(vista,
                    "¿Eliminar el reporte #" + reporteSeleccionado.getIdReporte() + "?",
                    "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;

            try {
                dao.delete(reporteSeleccionado);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al eliminar reporte: " + ex.getMessage());
            }
        });

        vista.btnLimpiar.addActionListener(e -> limpiar());

        vista.tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = vista.tabla.getSelectedRow();
                if (fila >= 0) {
                    reporteSeleccionado = vista.modeloTabla.getReporte(fila);
                    vista.txtIdReporte.setText(String.valueOf(reporteSeleccionado.getIdReporte()));
                    vista.txtFechaReporte.setText(String.valueOf(reporteSeleccionado.getFechaReporte()));
                    vista.cmbEstadoReporte.setSelectedItem(reporteSeleccionado.getEstadoReporte());
                    vista.txtDescripcion.setText(reporteSeleccionado.getDescripcion());
                    if (reporteSeleccionado.getPoliza() != null) {
                        vista.cmbPoliza.setSelectedItem(reporteSeleccionado.getPoliza());
                    }
                }
            }
        });
    }
}