package finalproject;

import java.util.Objects;

public class Cliente extends Persona {

    private int idCliente;
    private String rfc;
    private Domicilio domicilio;

    public Cliente() {
        super();
    }

    public Cliente(int idCliente, int idPersona, String primerNombre, String segundoNombre,
                   String apellidoPaterno, String apellidoMaterno, String telefono,
                   String correo, String rfc, Domicilio domicilio) {
        super(idPersona, primerNombre, segundoNombre, apellidoPaterno, apellidoMaterno, telefono, correo);
        this.idCliente = idCliente;
        this.rfc = rfc;
        this.domicilio = domicilio;
    }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public String getRfc() { return rfc; }
    public void setRfc(String rfc) { this.rfc = rfc; }

    public Domicilio getDomicilio() { return domicilio; }
    public void setDomicilio(Domicilio domicilio) { this.domicilio = domicilio; }

    public String consultarMisPolizas() {
        return "Pólizas asociadas al cliente: " + getNombreCompleto() + " (RFC: " + rfc + ")";
    }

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
        return getNombreCompleto() + (rfc != null && !rfc.isBlank() ? " (" + rfc + ")" : "");
    }
}