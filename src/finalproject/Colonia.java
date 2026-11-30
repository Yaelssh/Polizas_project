package finalproject;

import java.util.Objects;

public class Colonia {

    private int idColonia;
    private String nombreColonia;
    private String codigoPostal;
    private Municipio municipio;   
    public Colonia() {
    }

    public Colonia(int idColonia, String nombreColonia, String codigoPostal, Municipio municipio) {
        this.idColonia = idColonia;
        this.nombreColonia = nombreColonia;
        this.codigoPostal = codigoPostal;
        this.municipio = municipio;
    }

    public int getIdColonia() { return idColonia; }
    public void setIdColonia(int idColonia) { this.idColonia = idColonia; }

    public String getNombreColonia() { return nombreColonia; }
    public void setNombreColonia(String nombreColonia) { this.nombreColonia = nombreColonia; }

    public String getCodigoPostal() { return codigoPostal; }
    public void setCodigoPostal(String codigoPostal) { this.codigoPostal = codigoPostal; }

    public Municipio getMunicipio() { return municipio; }
    public void setMunicipio(Municipio municipio) { this.municipio = municipio; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Colonia)) return false;
        return idColonia == ((Colonia) o).idColonia;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idColonia);
    }

    @Override
    public String toString() {
        return nombreColonia;
    }
}