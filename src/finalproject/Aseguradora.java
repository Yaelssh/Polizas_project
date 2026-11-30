package finalproject;

import java.util.Objects;

public class Aseguradora extends Empresa {

    private int idAseguradora;

    public Aseguradora() {
        super();
    }

    public Aseguradora(int idAseguradora, String nombre, String rfc, String correo, String telefono) {
        super(nombre, rfc, correo, telefono);
        this.idAseguradora = idAseguradora;
    }

    public int getIdAseguradora() { return idAseguradora; }
    public void setIdAseguradora(int idAseguradora) { this.idAseguradora = idAseguradora; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Aseguradora)) return false;
        return idAseguradora == ((Aseguradora) o).idAseguradora;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idAseguradora);
    }
}