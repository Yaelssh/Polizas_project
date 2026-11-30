package finalproject;

public class Vendedor extends Trabajador {

    public Vendedor() {
        super();
    }

    public Vendedor(int idTrabajador, int idPersona, String primerNombre, String segundoNombre,
                    String apellidoPaterno, String apellidoMaterno, String telefono,
                    String correo, String numColaborador, Agencia agencia) {
        super(idTrabajador, idPersona, primerNombre, segundoNombre, apellidoPaterno,
              apellidoMaterno, telefono, correo, numColaborador, agencia);
    }

    @Override
    public Rol getRol() {
        return Rol.VENDEDOR;
    }

    public String capturarSolicitud() {
        return "Vendedor " + getNombreCompleto() + " capturando solicitud.";
    }

    public String consultarPolizasActivas() {
        return "Vendedor " + getNombreCompleto() + " consultando pólizas activas.";
    }
}