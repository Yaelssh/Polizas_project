package finalproject;

import java.util.Objects;

public class Municipio {

    private int idMunicipio;
    private String nombreMunicipio;
    private Estado estado;   
    public Municipio() {
    }

    public Municipio(int idMunicipio, String nombreMunicipio, Estado estado) {
        this.idMunicipio = idMunicipio;
        this.nombreMunicipio = nombreMunicipio;
        this.estado = estado;
    }

    public int getIdMunicipio() { return idMunicipio; }
    public void setIdMunicipio(int idMunicipio) { this.idMunicipio = idMunicipio; }

    public String getNombreMunicipio() { return nombreMunicipio; }
    public void setNombreMunicipio(String nombreMunicipio) { this.nombreMunicipio = nombreMunicipio; }

    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Municipio)) return false;
        return idMunicipio == ((Municipio) o).idMunicipio;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idMunicipio);
    }

    @Override
    public String toString() {
        return nombreMunicipio;
    }
}