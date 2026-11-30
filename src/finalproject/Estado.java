package finalproject;

import java.util.Objects;

public class Estado {

    private int idEstado;
    private String nombreEstado;

    public Estado() {
    }

    public Estado(int idEstado, String nombreEstado) {
        this.idEstado = idEstado;
        this.nombreEstado = nombreEstado;
    }

    public int getIdEstado() { return idEstado; }
    public void setIdEstado(int idEstado) { this.idEstado = idEstado; }

    public String getNombreEstado() { return nombreEstado; }
    public void setNombreEstado(String nombreEstado) { this.nombreEstado = nombreEstado; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Estado)) return false;
        return idEstado == ((Estado) o).idEstado;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idEstado);
    }

    @Override
    public String toString() {
        return nombreEstado;
    }
}