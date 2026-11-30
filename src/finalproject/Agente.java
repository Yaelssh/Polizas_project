package finalproject;

public class Agente extends Trabajador {

    public Agente() {
        setRol(Rol.AGENTE);
    }

    public Agente(int idTrabajador, int idPersona, String nombreCompleto,
                  String telefono, String correo, String numColaborador, Agencia agencia) {
        super(idTrabajador, idPersona, nombreCompleto, telefono, correo, numColaborador, Rol.AGENTE, agencia);
    }
}