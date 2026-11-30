package finalproject;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TipoVehiculoTM extends AbstractTableModel {

    private List<TipoVehiculo> lista = new ArrayList<>();
    private final String[] columnas = {"ID", "Tipo de Vehículo"};

    public void llenar(List<TipoVehiculo> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public TipoVehiculo getTipoVehiculo(int fila) {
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
        TipoVehiculo tv = lista.get(row);
        return (col == 0) ? tv.getIdTipo() : tv.getTipo();
    }
}