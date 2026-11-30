package finalproject;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class PagoTM extends AbstractTableModel {

    private List<Pago> lista = new ArrayList<>();
    private final String[] columnas = {"ID", "Núm. Póliza", "Cliente", "Fecha Pago", "Método de Pago", "Monto"};

    public void llenar(List<Pago> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public Pago getPago(int fila) {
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
        Pago p = lista.get(row);
        switch (col) {
            case 0: return p.getIdPago();
            case 1: return p.getPoliza() != null ? p.getPoliza().getNumPoliza() : "";
            case 2: return (p.getPoliza() != null && p.getPoliza().getCliente() != null)
                            ? p.getPoliza().getCliente().getNombreCompleto() : "";
            case 3: return p.getFechaPago();
            case 4: return p.getMetodoPago();
            case 5: return String.format("$%.2f", p.getMonto());
            default: return null;
        }
    }
}