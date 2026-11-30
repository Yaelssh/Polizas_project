package finalproject;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class MarcaTM extends AbstractTableModel {

    private List<Marca> lista = new ArrayList<>();
    private final String[] columnas = {"ID", "Marca"};

    public void llenar(List<Marca> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public Marca getMarca(int fila) {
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
        Marca m = lista.get(row);
        return (col == 0) ? m.getIdMarca() : m.getNombreMarca();
    }
}