package finalproject;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ModeloTM extends AbstractTableModel {

    private List<Modelo> lista = new ArrayList<>();
    private final String[] columnas = {"ID", "Marca", "Modelo"};

    public void llenar(List<Modelo> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public Modelo getModelo(int fila) {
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
        Modelo m = lista.get(row);
        switch (col) {
            case 0: return m.getIdModelo();
            case 1: return m.getMarca() != null ? m.getMarca().getNombreMarca() : "";
            case 2: return m.getNombreModelo();
            default: return null;
        }
    }
}