package finalproject;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class AgenciaTM extends AbstractTableModel {

    private List<Agencia> lista = new ArrayList<>();
    private final String[] columnas = {"ID", "Nombre", "RFC", "Correo", "Teléfono", "Ubicación"};

    public void llenar(List<Agencia> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public Agencia getAgencia(int fila) {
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
        Agencia a = lista.get(row);
        switch (col) {
            case 0: return a.getIdAgencia();
            case 1: return a.getNombre();
            case 2: return a.getRfc();
            case 3: return a.getCorreo();
            case 4: return a.getTelefono();
            case 5: return a.getUbicacion();
            default: return null;
        }
    }
}