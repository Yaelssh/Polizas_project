package finalproject;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class DomicilioTM extends AbstractTableModel {

    private List<Domicilio> lista = new ArrayList<>();
    private final String[] columnas = {"ID", "Estado", "Municipio", "Colonia", "Calle", "Número"};

    public void llenar(List<Domicilio> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public Domicilio getDomicilio(int fila) {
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
        Domicilio d = lista.get(row);
        Colonia c = d.getColonia();
        Municipio m = c != null ? c.getMunicipio() : null;
        Estado e = m != null ? m.getEstado() : null;
        switch (col) {
            case 0: return d.getIdDomicilio();
            case 1: return e != null ? e.getNombreEstado() : "";
            case 2: return m != null ? m.getNombreMunicipio() : "";
            case 3: return c != null ? c.getNombreColonia() : "";
            case 4: return d.getCalle();
            case 5: return d.getNumExterior();
            default: return null;
        }
    }
}