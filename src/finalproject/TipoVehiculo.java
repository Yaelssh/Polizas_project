package finalproject;

import java.util.Objects;

public class TipoVehiculo {

    private int idTipo;
    private String tipo;

    public TipoVehiculo() {
    }

    public TipoVehiculo(int idTipo, String tipo) {
        this.idTipo = idTipo;
        this.tipo = tipo;
    }

    public int getIdTipo() { return idTipo; }
    public void setIdTipo(int idTipo) { this.idTipo = idTipo; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TipoVehiculo)) return false;
        return idTipo == ((TipoVehiculo) o).idTipo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idTipo);
    }

    @Override
    public String toString() {
        return tipo;
    }
}