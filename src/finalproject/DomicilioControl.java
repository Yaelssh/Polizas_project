package finalproject;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class DomicilioControl {

    private final DomiciliosVista vista;
    private final DomicilioDAO dao = new DomicilioDAO();

    public DomicilioControl(DomiciliosVista vista) {
        this.vista = vista;
        eventos();
        cargarTabla();
    }

    public void cargarTabla() {
        try {
            vista.actualizarTabla(dao.read());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar direcciones: " + ex.getMessage());
        }
    }

    private void limpiar() {
        vista.txtId.setText("");
        vista.txtEstado.setText("");
        vista.txtMunicipio.setText("");
        vista.txtColonia.setText("");
        vista.txtCalle.setText("");
        vista.txtNumero.setText("");
        vista.tabla.clearSelection();
    }

    private Domicilio leerFormulario(int id) {
        String estado = vista.txtEstado.getText().trim();
        String municipio = vista.txtMunicipio.getText().trim();
        String colonia = vista.txtColonia.getText().trim();
        String calle = vista.txtCalle.getText().trim();
        String numero = vista.txtNumero.getText().trim();

        if (estado.isEmpty() || municipio.isEmpty() || colonia.isEmpty() || calle.isEmpty() || numero.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Completa todos los campos de la dirección.");
            return null;
        }

        Estado est = new Estado(0, estado);
        Municipio mun = new Municipio(0, municipio, est);
        Colonia col = new Colonia(0, colonia, "", mun);
        return new Domicilio(id, calle, numero, "", col);
    }

    private void eventos() {
        vista.btnAgregar.addActionListener(e -> {
            Domicilio d = leerFormulario(0);
            if (d == null) return;
            try {
                dao.create(d);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al guardar dirección: " + ex.getMessage());
            }
        });

        vista.btnActualizar.addActionListener(e -> {
            if (vista.txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Selecciona una dirección de la tabla.");
                return;
            }
            int id = Integer.parseInt(vista.txtId.getText());
            Domicilio d = leerFormulario(id);
            if (d == null) return;
            try {
                dao.update(d);
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al actualizar dirección: " + ex.getMessage());
            }
        });

        vista.btnEliminar.addActionListener(e -> {
            if (vista.txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Selecciona una dirección de la tabla.");
                return;
            }
            try {
                int id = Integer.parseInt(vista.txtId.getText());
                dao.delete(new Domicilio(id, "", "", "", null));
                limpiar();
                cargarTabla();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "No se puede eliminar (puede estar asignada a un cliente): " + ex.getMessage());
            }
        });

        vista.btnLimpiar.addActionListener(e -> limpiar());

        vista.tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = vista.tabla.getSelectedRow();
                if (fila >= 0) {
                    Domicilio d = vista.modeloTabla.getDomicilio(fila);
                    vista.txtId.setText(String.valueOf(d.getIdDomicilio()));
                    vista.txtCalle.setText(d.getCalle());
                    vista.txtNumero.setText(d.getNumExterior());
                    if (d.getColonia() != null) {
                        vista.txtColonia.setText(d.getColonia().getNombreColonia());
                        if (d.getColonia().getMunicipio() != null) {
                            vista.txtMunicipio.setText(d.getColonia().getMunicipio().getNombreMunicipio());
                            if (d.getColonia().getMunicipio().getEstado() != null) {
                                vista.txtEstado.setText(d.getColonia().getMunicipio().getEstado().getNombreEstado());
                            }
                        }
                    }
                }
            }
        });
    }
}