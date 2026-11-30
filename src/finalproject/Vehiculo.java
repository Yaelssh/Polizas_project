package finalproject;

import java.util.Objects;

public class Vehiculo {

    private int idVehiculo;
    private String placas;
    private String numeroSerie;
    private int anio;
    private Cliente cliente;
    private Modelo modelo;
    private TipoVehiculo tipoVehiculo;

    public Vehiculo() {
    }

    public Vehiculo(int idVehiculo, String placas, String numeroSerie, int anio,
                    Cliente cliente, Modelo modelo, TipoVehiculo tipoVehiculo) {
        this.idVehiculo = idVehiculo;
        this.placas = placas;
        this.numeroSerie = numeroSerie;
        this.anio = anio;
        this.cliente = cliente;
        this.modelo = modelo;
        this.tipoVehiculo = tipoVehiculo;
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

    public Modelo getModelo() { return modelo; }
    public void setModelo(Modelo modelo) { this.modelo = modelo; }

    public TipoVehiculo getTipoVehiculo() { return tipoVehiculo; }
    public void setTipoVehiculo(TipoVehiculo tipoVehiculo) { this.tipoVehiculo = tipoVehiculo; }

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
        String descModelo = "";
        if (modelo != null) {
            String marca = (modelo.getMarca() != null) ? modelo.getMarca().getNombreMarca() + " " : "";
            descModelo = " - " + marca + modelo.getNombreModelo() + " (" + anio + ")";
        }
        return placas + descModelo;
    }
}