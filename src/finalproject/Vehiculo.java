package finalproject;

import java.util.Objects;

public class Vehiculo {

    private int idVehiculo;
    private String placas;
    private String numeroSerie;
    private int anio;
    private Cliente cliente;
    private TipoVehiculo tipoVehiculo;
    private Modelo modelo;

    public Vehiculo() {
    }

    public Vehiculo(int idVehiculo, TipoVehiculo tipoVehiculo, Modelo modelo) {
        this.idVehiculo = idVehiculo;
        this.tipoVehiculo = tipoVehiculo;
        this.modelo = modelo;
    }

    public int getIdVehiculo() { return idVehiculo; }
    public void setIdVehiculo(int idVehiculo) { this.idVehiculo = idVehiculo; }

    public String getPlacas() { return placas; }
    public void setPlacas(String placas) { this.placas = placas; }

    public String getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public TipoVehiculo getTipoVehiculo() { return tipoVehiculo; }
    public void setTipoVehiculo(TipoVehiculo tipoVehiculo) { this.tipoVehiculo = tipoVehiculo; }

    public Modelo getModelo() { return modelo; }
    public void setModelo(Modelo modelo) { this.modelo = modelo; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehiculo)) return false;
        return idVehiculo == ((Vehiculo) o).idVehiculo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idVehiculo);
    }

    @Override
    public String toString() {
        String marca = (modelo != null && modelo.getMarca() != null) ? modelo.getMarca().getNombreMarca() : "";
        String mod = modelo != null ? modelo.getNombreModelo() : "";
        String tipo = tipoVehiculo != null ? tipoVehiculo.getTipo() : "";
        return marca + " " + mod + " (" + tipo + ")";
    }
}