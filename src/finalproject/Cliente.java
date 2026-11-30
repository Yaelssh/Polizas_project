package finalproject;

import java.util.Objects;

public class Cliente extends Persona {

    private int idCliente;
    private int edad;
    private String rfc;

    public Cliente() {
    }

    public Cliente(int idCliente, int idPersona, String nombreCompleto, int edad,
                   String rfc, String telefono, String correo) {
        super(idPersona, nombreCompleto, "", "", "", telefono, correo);
        this.idCliente = idCliente;
        this.edad = edad;
        this.rfc = rfc;
    }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getRfc() { return rfc; }
    public void setRfc(String rfc) { this.rfc = rfc; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cliente)) return false;
        return idCliente == ((Cliente) o).idCliente;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idCliente);
    }

    @Override
    public String toString() {
        return getNombreCompleto() + " (" + rfc + ")";
    }
}