package finalproject;

import java.util.Objects;

public abstract class Trabajador extends Persona {

    protected int idTrabajador;
    protected String numColaborador;
    protected Agencia agencia;

    public Trabajador() {
        super();
    }

    public Trabajador(int idTrabajador, int idPersona, String primerNombre, String segundoNombre,
                      String apellidoPaterno, String apellidoMaterno, String telefono,
                      String correo, String numColaborador, Agencia agencia) {
        super(idPersona, primerNombre, segundoNombre, apellidoPaterno, apellidoMaterno, telefono, correo);
        this.idTrabajador = idTrabajador;
        this.numColaborador = numColaborador;
        this.agencia = agencia;
    }

    public int getIdTrabajador() { return idTrabajador; }
    public void setIdTrabajador(int idTrabajador) { this.idTrabajador = idTrabajador; }

    public String getNumColaborador() { return numColaborador; }
    public void setNumColaborador(String numColaborador) { this.numColaborador = numColaborador; }

    public Agencia getAgencia() { return agencia; }
    public void setAgencia(Agencia agencia) { this.agencia = agencia; }

    public abstract Rol getRol();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Trabajador)) return false;
        return idTrabajador == ((Trabajador) o).idTrabajador;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idTrabajador);
    }

    @Override
    public String toString() {
        return getNombreCompleto() + (numColaborador != null ? " (" + numColaborador + ")" : "");
    }
}