package finalproject;

import java.util.Objects;

public class Agencia extends Empresa {

    private int idAgencia;
    private String ubicacion;

    public Agencia() {
        super();
    }

    public Agencia(int idAgencia, String nombre, String rfc, String correo, String telefono, String ubicacion) {
        super(nombre, rfc, correo, telefono);
        this.idAgencia = idAgencia;
        this.ubicacion = ubicacion;
    }

    public int getIdAgencia() { return idAgencia; }
    public void setIdAgencia(int idAgencia) { this.idAgencia = idAgencia; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Agencia)) return false;
        return idAgencia == ((Agencia) o).idAgencia;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idAgencia);
    }
}