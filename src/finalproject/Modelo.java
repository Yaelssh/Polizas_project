package finalproject;

import java.util.Objects;

public class Modelo {

    private int idModelo;
    private String nombreModelo;
    private Marca marca;

    public Modelo() {
    }

    public Modelo(int idModelo, String nombreModelo, Marca marca) {
        this.idModelo = idModelo;
        this.nombreModelo = nombreModelo;
        this.marca = marca;
    }

    public int getIdModelo() { return idModelo; }
    public void setIdModelo(int idModelo) { this.idModelo = idModelo; }

    public String getNombreModelo() { return nombreModelo; }
    public void setNombreModelo(String nombreModelo) { this.nombreModelo = nombreModelo; }

    public Marca getMarca() { return marca; }
    public void setMarca(Marca marca) { this.marca = marca; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Modelo)) return false;
        return idModelo == ((Modelo) o).idModelo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idModelo);
    }

    @Override
    public String toString() {
        return nombreModelo;
    }
}