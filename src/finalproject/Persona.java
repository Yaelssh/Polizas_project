package finalproject;

import java.util.Objects;

public class Persona {

    protected int idPersona;
    protected String primerNombre;
    protected String segundoNombre;
    protected String apellidoPaterno;
    protected String apellidoMaterno;
    protected String telefono;
    protected String correo;

    public Persona() {
    }

    public Persona(String primerNombre, String segundoNombre, String apellidoPaterno,
                   String apellidoMaterno, String telefono, String correo) {
        this.primerNombre = primerNombre;
        this.segundoNombre = segundoNombre;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.telefono = telefono;
        this.correo = correo;
    }

    public Persona(int idPersona, String primerNombre, String segundoNombre,
                   String apellidoPaterno, String apellidoMaterno, String telefono, String correo) {
        this(primerNombre, segundoNombre, apellidoPaterno, apellidoMaterno, telefono, correo);
        this.idPersona = idPersona;
    }

    public int getIdPersona() { return idPersona; }
    public void setIdPersona(int idPersona) { this.idPersona = idPersona; }

    public String getPrimerNombre() { return primerNombre; }
    public void setPrimerNombre(String primerNombre) { this.primerNombre = primerNombre; }

    public String getSegundoNombre() { return segundoNombre; }
    public void setSegundoNombre(String segundoNombre) { this.segundoNombre = segundoNombre; }

    public String getApellidoPaterno() { return apellidoPaterno; }
    public void setApellidoPaterno(String apellidoPaterno) { this.apellidoPaterno = apellidoPaterno; }

    public String getApellidoMaterno() { return apellidoMaterno; }
    public void setApellidoMaterno(String apellidoMaterno) { this.apellidoMaterno = apellidoMaterno; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getNombreCompleto() {
        StringBuilder sb = new StringBuilder();
        if (primerNombre != null && !primerNombre.isBlank()) sb.append(primerNombre.trim()).append(" ");
        if (segundoNombre != null && !segundoNombre.isBlank()) sb.append(segundoNombre.trim()).append(" ");
        if (apellidoPaterno != null && !apellidoPaterno.isBlank()) sb.append(apellidoPaterno.trim()).append(" ");
        if (apellidoMaterno != null && !apellidoMaterno.isBlank()) sb.append(apellidoMaterno.trim());
        return sb.toString().trim();
    }

    public String consultar() {
        return getNombreCompleto()
                + " | Tel: " + (telefono != null ? telefono : "")
                + " | Correo: " + (correo != null ? correo : "");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Persona)) return false;
        return idPersona == ((Persona) o).idPersona;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPersona);
    }

    @Override
    public String toString() {
        return getNombreCompleto();
    }
}