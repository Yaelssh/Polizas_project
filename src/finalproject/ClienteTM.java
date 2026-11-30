package finalproject;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ClienteTM extends AbstractTableModel {

    private List<Cliente> lista = new ArrayList<>();
    private final String[] columnas = {"ID", "Nombre Completo", "RFC", "Teléfono", "Correo", "Domicilio"};

    public void llenar(List<Cliente> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public Cliente getCliente(int fila) {
        return lista.get(fila);
    }

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    @Override
    public String getColumnName(int col) {
        return columnas[col];
    }

    @Override
    public Object getValueAt(int row, int col) {
        Cliente c = lista.get(row);
        switch (col) {
            case 0: return c.getIdCliente();
            case 1: return c.getNombreCompleto();
            case 2: return c.getRfc();
            case 3: return c.getTelefono();
            case 4: return c.getCorreo();
            case 5: return formatearDomicilio(c.getDomicilio());
            default: return null;
        }
    }

    private String formatearDomicilio(Domicilio d) {
        if (d == null) return "";
        String dir = d.getCalle() + " #" + d.getNumExterior();
        if (d.getNumInterior() != null && !d.getNumInterior().isBlank()) {
            dir += " Int. " + d.getNumInterior();
        }
        if (d.getColonia() != null) {
            dir += ", " + d.getColonia().getNombreColonia();
            if (d.getColonia().getMunicipio() != null) {
                dir += ", " + d.getColonia().getMunicipio().getNombreMunicipio();
            }
        }
        return dir;
    }
}