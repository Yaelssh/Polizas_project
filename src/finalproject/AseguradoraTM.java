package finalproject;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class AseguradoraTM extends AbstractTableModel {

    private List<Aseguradora> lista = new ArrayList<>();
    private final String[] columnas = {"ID", "Nombre", "RFC", "Correo", "Teléfono"};

    public void llenar(List<Aseguradora> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public Aseguradora getAseguradora(int fila) {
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
        Aseguradora a = lista.get(row);
        switch (col) {
            case 0: return a.getIdAseguradora();
            case 1: return a.getNombre();
            case 2: return a.getRfc();
            case 3: return a.getCorreo();
            case 4: return a.getTelefono();
            default: return null;
        }
    }
}