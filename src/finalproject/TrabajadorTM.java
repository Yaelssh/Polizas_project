package finalproject;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TrabajadorTM extends AbstractTableModel {

    private List<Trabajador> lista = new ArrayList<>();
    private final String[] columnas = {"ID", "Num. Colaborador", "Puesto", "Nombre Completo", "Teléfono", "Correo", "Agencia"};

    public void llenar(List<Trabajador> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public Trabajador getTrabajador(int fila) {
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
        Trabajador t = lista.get(row);
        switch (col) {
            case 0: return t.getIdTrabajador();
            case 1: return t.getNumColaborador();
            case 2: return t.getRol().getEtiqueta();
            case 3: return t.getNombreCompleto();
            case 4: return t.getTelefono();
            case 5: return t.getCorreo();
            case 6: return t.getAgencia() != null ? t.getAgencia().getNombre() : "";
            default: return null;
        }
    }
}