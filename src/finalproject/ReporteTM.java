package finalproject;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ReporteTM extends AbstractTableModel {

    private List<Reporte> lista = new ArrayList<>();
    private final String[] columnas = {"ID", "Núm. Póliza", "Cliente", "Placas", "Fecha Reporte", "Estado", "Descripción"};

    public void llenar(List<Reporte> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public Reporte getReporte(int fila) {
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
        Reporte r = lista.get(row);
        switch (col) {
            case 0: return r.getIdReporte();
            case 1: return r.getPoliza() != null ? r.getPoliza().getNumPoliza() : "";
            case 2: return (r.getPoliza() != null && r.getPoliza().getCliente() != null)
                            ? r.getPoliza().getCliente().getNombreCompleto() : "";
            case 3: return (r.getPoliza() != null && r.getPoliza().getVehiculo() != null)
                            ? r.getPoliza().getVehiculo().getPlacas() : "";
            case 4: return r.getFechaReporte();
            case 5: return r.getEstadoReporte();
            case 6: return r.getDescripcion();
            default: return null;
        }
    }
}