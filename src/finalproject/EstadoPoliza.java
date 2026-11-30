package finalproject;

public enum EstadoPoliza {

    // Cada valor lleva el texto que se muestra en pantalla
    ACTIVA("Activa"),
    CANCELADA("Cancelada"),
    VENCIDA("Vencida");

    private final String etiqueta;

    // Los constructores de un enum son siempre privados
    EstadoPoliza(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    // Convierte el texto de la BD en el enum.
    // Devuelve null en vez de lanzar excepción si no coincide.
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

    // Lo que se ve en combos, tablas y mensajes
    @Override
    public String toString() {
        return etiqueta;
    }
}