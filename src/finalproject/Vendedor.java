package finalproject;

public class Vendedor extends Trabajador {

    public Vendedor() {
        setRol(Rol.VENDEDOR);
    }

    public Vendedor(int idTrabajador, int idPersona, String nombreCompleto,
                    String telefono, String correo, String numColaborador, Agencia agencia) {
        super(idTrabajador, idPersona, nombreCompleto, telefono, correo, numColaborador, Rol.VENDEDOR, agencia);
    }
}