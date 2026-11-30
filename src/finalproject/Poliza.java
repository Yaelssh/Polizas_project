package finalproject;

import java.time.LocalDate;
import java.util.Objects;

public class Poliza {

    private int idPoliza;
    private String numPoliza;
    private String placas;
    private double precio;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private EstadoPoliza estado;
    private Cliente cliente;
    private Vehiculo vehiculo;
    private Cobertura cobertura;
    private Aseguradora aseguradora;
    private Agente agente;

    public Poliza() {
    }

    public Poliza(int idPoliza, String numPoliza, String placas, double precio,
                  LocalDate fechaInicio, LocalDate fechaFin, EstadoPoliza estado,
                  Cliente cliente, Vehiculo vehiculo, Cobertura cobertura,
                  Aseguradora aseguradora, Agente agente) {
        this.idPoliza = idPoliza;
        this.numPoliza = numPoliza;
        this.placas = placas;
        this.precio = precio;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
        this.cliente = cliente;
        this.vehiculo = vehiculo;
        this.cobertura = cobertura;
        this.aseguradora = aseguradora;
        this.agente = agente;
        if (this.vehiculo != null) {
            this.vehiculo.setPlacas(placas);
            this.vehiculo.setCliente(cliente);
        }
    }

    public int getIdPoliza() { return idPoliza; }
    public void setIdPoliza(int idPoliza) { this.idPoliza = idPoliza; }

    public String getNumPoliza() { return numPoliza; }
    public void setNumPoliza(String numPoliza) { this.numPoliza = numPoliza; }

    public String getPlacas() { return placas; }
    public void setPlacas(String placas) { this.placas = placas; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }

    public EstadoPoliza getEstado() { return estado; }
    public void setEstado(EstadoPoliza estado) { this.estado = estado; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Vehiculo getVehiculo() { return vehiculo; }
    public void setVehiculo(Vehiculo vehiculo) { this.vehiculo = vehiculo; }

    public Cobertura getCobertura() { return cobertura; }
    public void setCobertura(Cobertura cobertura) { this.cobertura = cobertura; }

    public Aseguradora getAseguradora() { return aseguradora; }
    public void setAseguradora(Aseguradora aseguradora) { this.aseguradora = aseguradora; }

    public Agente getAgente() { return agente; }
    public void setAgente(Agente agente) { this.agente = agente; }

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