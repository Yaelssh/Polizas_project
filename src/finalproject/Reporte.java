package finalproject;

import java.time.LocalDate;
import java.util.Objects;

public class Reporte {

    private int idReporte;
    private String descripcion;
    private LocalDate fechaReporte;
    private String estadoReporte;
    private Poliza poliza;

    public Reporte() {
    }

    public Reporte(int idReporte, String descripcion, LocalDate fechaReporte, String estadoReporte, Poliza poliza) {
        this.idReporte = idReporte;
        this.descripcion = descripcion;
        this.fechaReporte = fechaReporte;
        this.estadoReporte = estadoReporte;
        this.poliza = poliza;
    }

    public int getIdReporte() { return idReporte; }
    public void setIdReporte(int idReporte) { this.idReporte = idReporte; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public LocalDate getFechaReporte() { return fechaReporte; }
    public void setFechaReporte(LocalDate fechaReporte) { this.fechaReporte = fechaReporte; }

    public String getEstadoReporte() { return estadoReporte; }
    public void setEstadoReporte(String estadoReporte) { this.estadoReporte = estadoReporte; }

    public Poliza getPoliza() { return poliza; }
    public void setPoliza(Poliza poliza) { this.poliza = poliza; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Reporte)) return false;
        return idReporte == ((Reporte) o).idReporte;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idReporte);
    }

    @Override
    public String toString() {
        return "Reporte #" + idReporte + " (" + estadoReporte + ")";
    }
}