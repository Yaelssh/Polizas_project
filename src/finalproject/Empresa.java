package finalproject;

public abstract class Empresa {

    protected String nombre;
    protected String rfc;
    protected String correo;
    protected String telefono;

    public Empresa() {
    }

    public Empresa(String nombre, String rfc, String correo, String telefono) {
        this.nombre = nombre;
        this.rfc = rfc;
        this.correo = correo;
        this.telefono = telefono;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getRfc() { return rfc; }
    public void setRfc(String rfc) { this.rfc = rfc; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    @Override
    public String toString() {
        return nombre;
    }
}