package finalproject;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ClienteTM extends AbstractTableModel {

    private List<Cliente> lista = new ArrayList<>();
    private final String[] columnas = {"ID", "Nombre Completo", "Edad", "RFC", "Teléfono", "Correo"};

    public void llenar(List<Cliente> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public Cliente getCliente(int fila) {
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
        Cliente c = lista.get(row);
        switch (col) {
            case 0: return c.getIdCliente();
            case 1: return c.getNombreCompleto();
            case 2: return c.getEdad();
            case 3: return c.getRfc();
            case 4: return c.getTelefono();
            case 5: return c.getCorreo();
            default: return null;
        }
    }
}