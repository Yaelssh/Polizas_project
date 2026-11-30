package finalproject;

import java.util.Objects;

public class Domicilio {

    private int idDomicilio;
    private String calle;
    private String numExterior;
    private String numInterior;   
    private Colonia colonia;      

    public Domicilio() {
    }

    public Domicilio(int idDomicilio, String calle, String numExterior,
                     String numInterior, Colonia colonia) {
        this.idDomicilio = idDomicilio;
        this.calle = calle;
        this.numExterior = numExterior;
        this.numInterior = numInterior;
        this.colonia = colonia;
    }

    public int getIdDomicilio() { return idDomicilio; }
    public void setIdDomicilio(int idDomicilio) { this.idDomicilio = idDomicilio; }

    public String getCalle() { return calle; }
    public void setCalle(String calle) { this.calle = calle; }

    public String getNumExterior() { return numExterior; }
    public void setNumExterior(String numExterior) { this.numExterior = numExterior; }

    public String getNumInterior() { return numInterior; }
    public void setNumInterior(String numInterior) { this.numInterior = numInterior; }

    public Colonia getColonia() { return colonia; }
    public void setColonia(Colonia colonia) { this.colonia = colonia; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Domicilio)) return false;
        return idDomicilio == ((Domicilio) o).idDomicilio;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idDomicilio);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(calle == null ? "" : calle);
        if (numExterior != null && !numExterior.isBlank()) {
            sb.append(" ").append(numExterior);
        }
        if (numInterior != null && !numInterior.isBlank()) {
            sb.append(" Int. ").append(numInterior);
        }
        if (colonia != null) {
            sb.append(", ").append(colonia);
        }
        return sb.toString();
    }
}