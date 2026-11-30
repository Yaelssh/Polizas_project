package finalproject;

import java.util.Objects;

public class Marca {

    private int idMarca;
    private String nombreMarca;

    public Marca() {
    }

    public Marca(int idMarca, String nombreMarca) {
        this.idMarca = idMarca;
        this.nombreMarca = nombreMarca;
    }

    public int getIdMarca() { return idMarca; }
    public void setIdMarca(int idMarca) { this.idMarca = idMarca; }

    public String getNombreMarca() { return nombreMarca; }
    public void setNombreMarca(String nombreMarca) { this.nombreMarca = nombreMarca; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Marca)) return false;
        return idMarca == ((Marca) o).idMarca;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idMarca);
    }

    @Override
    public String toString() {
        return nombreMarca;
    }
}