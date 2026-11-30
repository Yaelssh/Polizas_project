package finalproject;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class PolizasActivasTM extends AbstractTableModel {

    private String[] columnas = new String[0];
    private List<Object[]> datosCompletos = new ArrayList<>();
    private List<Object[]> datosFiltrados = new ArrayList<>();

    public void llenar(String[] columnas, List<Object[]> datos) {
        this.columnas = columnas != null ? columnas : new String[0];
        this.datosCompletos = datos != null ? datos : new ArrayList<>();
        this.datosFiltrados = new ArrayList<>(this.datosCompletos);
        fireTableStructureChanged();
    }

    public void filtrar(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            datosFiltrados = new ArrayList<>(datosCompletos);
        } else {
            String criterio = texto.trim().toLowerCase();
            List<Object[]> resultado = new ArrayList<>();
            for (Object[] fila : datosCompletos) {
                for (Object celda : fila) {
                    if (celda != null && celda.toString().toLowerCase().contains(criterio)) {
                        resultado.add(fila);
                        break;
                    }
                }
            }
            datosFiltrados = resultado;
        }
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return datosFiltrados.size();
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
        return datosFiltrados.get(row)[col];
    }
}