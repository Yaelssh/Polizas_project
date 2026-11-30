package finalproject;

import java.time.LocalDate;
import java.util.Objects;

public class Poliza {

    private int idPoliza;
    private String numPoliza;
    private double precio;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private EstadoPoliza estado;
    private Vehiculo vehiculo;
    private Agencia agencia;
    private Aseguradora aseguradora;
    private Cobertura cobertura;
    private Agente agente;

    public Poliza() {
    }

    public Poliza(int idPoliza, String numPoliza, double precio, LocalDate fechaInicio,
                  LocalDate fechaFin, EstadoPoliza estado, Vehiculo vehiculo,
                  Agencia agencia, Aseguradora aseguradora, Cobertura cobertura, Agente agente) {
        this.idPoliza = idPoliza;
        this.numPoliza = numPoliza;
        this.precio = precio;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
        this.vehiculo = vehiculo;
        this.agencia = agencia;
        this.aseguradora = aseguradora;
        this.cobertura = cobertura;
        this.agente = agente;
    }

    public int getIdPoliza() { return idPoliza; }
    public void setIdPoliza(int idPoliza) { this.idPoliza = idPoliza; }

    public String getNumPoliza() { return numPoliza; }
    public void setNumPoliza(String numPoliza) { this.numPoliza = numPoliza; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }

    public EstadoPoliza getEstado() { return estado; }
    public void setEstado(EstadoPoliza estado) { this.estado = estado; }

    public Vehiculo getVehiculo() { return vehiculo; }
    public void setVehiculo(Vehiculo vehiculo) { this.vehiculo = vehiculo; }

    public Agencia getAgencia() { return agencia; }
    public void setAgencia(Agencia agencia) { this.agencia = agencia; }

    public Aseguradora getAseguradora() { return aseguradora; }
    public void setAseguradora(Aseguradora aseguradora) { this.aseguradora = aseguradora; }

    public Cobertura getCobertura() { return cobertura; }
    public void setCobertura(Cobertura cobertura) { this.cobertura = cobertura; }

    public Agente getAgente() { return agente; }
    public void setAgente(Agente agente) { this.agente = agente; }

    public Cliente getCliente() {
        return vehiculo != null ? vehiculo.getCliente() : null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Poliza)) return false;
        return idPoliza == ((Poliza) o).idPoliza;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPoliza);
    }

    @Override
    public String toString() {
        return numPoliza;
    }
}