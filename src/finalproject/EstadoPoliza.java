package finalproject;

public enum EstadoPoliza {


    ACTIVA("Activa"),
    CANCELADA("Cancelada"),
    VENCIDA("Vencida");

    private final String etiqueta;


    EstadoPoliza(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }


    public static EstadoPoliza desdeBD(String texto) {
        if (texto == null) {
            return null;
        }
        try {
            return EstadoPoliza.valueOf(texto.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }


    @Override
    public String toString() {
        return etiqueta;
    }
}