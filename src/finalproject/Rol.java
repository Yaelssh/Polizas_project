package finalproject;

public enum Rol {
    ADMIN("Administrador"),
    AGENTE("Agente"),
    VENDEDOR("Vendedor"),
    CLIENTE("Cliente");

    private final String etiqueta;

    Rol(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public static Rol desdeBD(String valor) {
        if (valor == null) return AGENTE;
        for (Rol r : values()) {
            if (r.name().equalsIgnoreCase(valor.trim()) || r.etiqueta.equalsIgnoreCase(valor.trim())) {
                return r;
            }
        }
        return AGENTE;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}