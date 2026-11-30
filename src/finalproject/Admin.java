package finalproject;

public class Admin extends Trabajador {

    public Admin() {
        setRol(Rol.ADMIN);
    }

    public Admin(int idTrabajador, int idPersona, String nombreCompleto,
                 String telefono, String correo, String numColaborador, Agencia agencia) {
        super(idTrabajador, idPersona, nombreCompleto, telefono, correo, numColaborador, Rol.ADMIN, agencia);
    }
}