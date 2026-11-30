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


    public boolean esTrabajador() {
        return this != CLIENTE;
    }


    public static Rol desdeBD(String texto) {
        if (texto == null) {
            return null;
        }
        try {
            return Rol.valueOf(texto.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}