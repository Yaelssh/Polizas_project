package finalproject;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class CoberturaTM extends AbstractTableModel {

    private List<Cobertura> lista = new ArrayList<>();
    private final String[] columnas = {"ID", "Tipo de Cobertura", "Monto", "Vigencia"};

    public void llenar(List<Cobertura> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public Cobertura getCobertura(int fila) {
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
        Cobertura c = lista.get(row);
        switch (col) {
            case 0: return c.getIdCobertura();
            case 1: return c.getTipo();
            case 2: return String.format("$%.2f", c.getMonto());
            case 3: return c.getVigencia();
            default: return null;
        }
    }
}