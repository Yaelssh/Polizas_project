package finalproject;

import java.util.Objects;

public abstract class Trabajador extends Persona {

    private int idTrabajador;
    private String numColaborador;
    private Rol rol;
    private Agencia agencia;

    public Trabajador() {
    }

    public Trabajador(int idTrabajador, int idPersona, String nombreCompleto,
                      String telefono, String correo, String numColaborador, Rol rol, Agencia agencia) {
        super(idPersona, nombreCompleto, "", "", "", telefono, correo);
        this.idTrabajador = idTrabajador;
        this.numColaborador = numColaborador;
        this.rol = rol;
        this.agencia = agencia;
    }

    public int getIdTrabajador() { return idTrabajador; }
    public void setIdTrabajador(int idTrabajador) { this.idTrabajador = idTrabajador; }

    public String getNumColaborador() { return numColaborador; }
    public void setNumColaborador(String numColaborador) { this.numColaborador = numColaborador; }

    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }

    public Agencia getAgencia() { return agencia; }
    public void setAgencia(Agencia agencia) { this.agencia = agencia; }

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
        if (idTrabajador == 0) return "-- Sin agente asignado --";
        return getNombreCompleto() + " (" + numColaborador + ")";
    }
}