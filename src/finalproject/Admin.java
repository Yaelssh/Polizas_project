package finalproject;

public class Admin extends Trabajador {

    public Admin() {
        super();
    }

    public Admin(int idTrabajador, int idPersona, String primerNombre, String segundoNombre,
                 String apellidoPaterno, String apellidoMaterno, String telefono,
                 String correo, String numColaborador, Agencia agencia) {
        super(idTrabajador, idPersona, primerNombre, segundoNombre, apellidoPaterno,
              apellidoMaterno, telefono, correo, numColaborador, agencia);
    }

    @Override
    public Rol getRol() {
        return Rol.ADMIN;
    }

    public String administrarCatalogos() {
        return "Administrador " + getNombreCompleto() + " gestionando catálogos del sistema.";
    }
}