package finalproject;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class VehiculoTM extends AbstractTableModel {

    private List<Vehiculo> lista = new ArrayList<>();
    private final String[] columnas = {"ID", "Tipo", "Marca", "Modelo"};

    public void llenar(List<Vehiculo> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public Vehiculo getVehiculo(int fila) {
        return lista.get(fila);
    }

    @Override
    public int getRowCount() { return lista.size(); }

    @Override
    public int getColumnCount() { return columnas.length; }

    @Override
    public String getColumnName(int col) { return columnas[col]; }

    @Override
    public Object getValueAt(int row, int col) {
        Vehiculo v = lista.get(row);
        switch (col) {
            case 0: return v.getIdVehiculo();
            case 1: return v.getTipoVehiculo() != null ? v.getTipoVehiculo().getTipo() : "";
            case 2: return (v.getModelo() != null && v.getModelo().getMarca() != null)
                    ? v.getModelo().getMarca().getNombreMarca() : "";
            case 3: return v.getModelo() != null ? v.getModelo().getNombreModelo() : "";
            default: return null;
        }
    }
}