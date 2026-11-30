package finalproject;

public class Agente extends Trabajador {

    public Agente() {
        super();
    }

    public Agente(int idTrabajador, int idPersona, String primerNombre, String segundoNombre,
                  String apellidoPaterno, String apellidoMaterno, String telefono,
                  String correo, String numColaborador, Agencia agencia) {
        super(idTrabajador, idPersona, primerNombre, segundoNombre, apellidoPaterno,
              apellidoMaterno, telefono, correo, numColaborador, agencia);
    }

    @Override
    public Rol getRol() {
        return Rol.AGENTE;
    }

    public String registrarVehiculo() {
        return "Agente " + getNombreCompleto() + " registrando vehículo.";
    }

    public String registrarPoliza() {
        return "Agente " + getNombreCompleto() + " emitiendo póliza.";
    }

    public String renovarContrato() {
        return "Agente " + getNombreCompleto() + " renovando contrato de póliza.";
    }
}