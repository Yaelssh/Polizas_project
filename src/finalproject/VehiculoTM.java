package finalproject;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class VehiculoTM extends AbstractTableModel {

    private List<Vehiculo> lista = new ArrayList<>();
    private final String[] columnas = {"ID", "Cliente", "Placas", "Núm. Serie", "Marca", "Modelo", "Año", "Tipo"};

    public void llenar(List<Vehiculo> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public Vehiculo getVehiculo(int fila) {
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
        Vehiculo v = lista.get(row);
        switch (col) {
            case 0: return v.getIdVehiculo();
            case 1: return v.getCliente() != null ? v.getCliente().getNombreCompleto() : "";
            case 2: return v.getPlacas();
            case 3: return v.getNumeroSerie();
            case 4: return (v.getModelo() != null && v.getModelo().getMarca() != null)
                            ? v.getModelo().getMarca().getNombreMarca() : "";
            case 5: return v.getModelo() != null ? v.getModelo().getNombreModelo() : "";
            case 6: return v.getAnio();
            case 7: return v.getTipoVehiculo() != null ? v.getTipoVehiculo().getTipo() : "";
            default: return null;
        }
    }
}