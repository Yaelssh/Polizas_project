package finalproject;

public enum EstadoSolicitud {


    PENDIENTE("Pendiente"),
    ATENDIDA("Atendida"),
    RECHAZADA("Rechazada");

    private final String etiqueta;


    EstadoSolicitud(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }


    public static EstadoSolicitud desdeBD(String texto) {
        if (texto == null) {
            return null;
        }
        try {
            return EstadoSolicitud.valueOf(texto.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }


    public boolean estaPendiente() {
        return this == PENDIENTE;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
