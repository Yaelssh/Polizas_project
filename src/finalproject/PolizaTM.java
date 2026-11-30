package finalproject;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class PolizaTM extends AbstractTableModel {

    private List<Poliza> lista = new ArrayList<>();
    private final String[] columnas = {
        "ID", "Núm. Póliza", "Cliente", "Vehículo", "Aseguradora",
        "Cobertura", "Agencia", "Agente", "Inicio", "Fin", "Precio", "Estado"
    };

    public void llenar(List<Poliza> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public Poliza getPoliza(int fila) {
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
        Poliza p = lista.get(row);
        switch (col) {
            case 0: return p.getIdPoliza();
            case 1: return p.getNumPoliza();
            case 2: return p.getCliente() != null ? p.getCliente().getNombreCompleto() : "";
            case 3: return p.getVehiculo() != null ? p.getVehiculo().toString() : "";
            case 4: return p.getAseguradora() != null ? p.getAseguradora().getNombre() : "";
            case 5: return p.getCobertura() != null ? p.getCobertura().getTipo() : "";
            case 6: return p.getAgencia() != null ? p.getAgencia().getNombre() : "";
            case 7: return p.getAgente() != null ? p.getAgente().getNombreCompleto() : "";
            case 8: return p.getFechaInicio();
            case 9: return p.getFechaFin();
            case 10: return String.format("$%.2f", p.getPrecio());
            case 11: return p.getEstado() != null ? p.getEstado().toString() : "";
            default: return null;
        }
    }
}