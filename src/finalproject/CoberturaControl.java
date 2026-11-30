package finalproject;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class CoberturaControl {

    private final CoberturaVista vista;
    private final CoberturaDAO dao = new CoberturaDAO();

    public CoberturaControl(CoberturaVista vista) {
        this.vista = vista;
        eventos();
        cargarTabla();
    }

    public void cargarTabla() {
        try {
            vista.actualizarTabla(dao.read());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar coberturas: " + ex.getMessage());
        }
    }

    private void limpiar() {
        vista.txtId.setText("");
        vista.txtTipo.setText("");
        vista.txtMonto.setText("");
        vista.txtVigencia.setText("");
        vista.tabla.clearSelection();
    }

    private Cobertura leerFormulario(int id) {
        String tipo = vista.txtTipo.getText().trim();
        String montoTxt = vista.txtMonto.getText().trim();
        String vigencia = vista.txtVigencia.getText().trim();

        if (tipo.isEmpty() || montoTxt.isEmpty() || vigencia.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Completa tipo, monto y vigencia.");
            return null;
        }
        double monto;
        try {
            monto = Double.parseDouble(montoTxt);
            if (monto <= 0) {
                JOptionPane.showMessageDialog(vista, "El monto debe ser mayor a 0.");
                return null;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Ingresa un monto numérico válido.");
            return null;
        }
        return new Cobertura(id, tipo, monto, vigencia);
    }

    private void eventos() {
        vista.btnAgregar.addActionListener(e -> {
            Cobertura c = leerFormulario(0);
            if (c == null) return;
            try {
                dao.create(c);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al guardar cobertura: " + ex.getMessage());
            }
        });

        vista.btnActualizar.addActionListener(e -> {
            if (vista.txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Selecciona una cobertura de la tabla.");
                return;
            }
            Cobertura c = leerFormulario(Integer.parseInt(vista.txtId.getText()));
            if (c == null) return;
            try {
                dao.update(c);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al actualizar cobertura: " + ex.getMessage());
            }
        });

        vista.btnEliminar.addActionListener(e -> {
            if (vista.txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Selecciona una cobertura de la tabla.");
                return;
            }
            try {
                dao.delete(new Cobertura(Integer.parseInt(vista.txtId.getText()), "", 0, ""));
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "No se puede eliminar (está asignada a una póliza): " + ex.getMessage());
            }
        });

        vista.btnLimpiar.addActionListener(e -> limpiar());

        vista.tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = vista.tabla.getSelectedRow();
                if (fila >= 0) {
                    Cobertura c = vista.modeloTabla.getCobertura(fila);
                    vista.txtId.setText(String.valueOf(c.getIdCobertura()));
                    vista.txtTipo.setText(c.getTipo());
                    vista.txtMonto.setText(String.valueOf(c.getMonto()));
                    vista.txtVigencia.setText(c.getVigencia());
                }
            }
        });
    }
}