package finalproject;

public enum EstadoPoliza {
    ACTIVA("Activa"),
    VENCIDA("Vencida"),
    CANCELADA("Cancelada");

    private final String etiqueta;

    EstadoPoliza(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public static EstadoPoliza desdeBD(String valor) {
        if (valor == null) return ACTIVA;
        for (EstadoPoliza e : values()) {
            if (e.name().equalsIgnoreCase(valor.trim()) || e.etiqueta.equalsIgnoreCase(valor.trim())) {
                return e;
            }
        }
        return ACTIVA;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}