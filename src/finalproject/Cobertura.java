package finalproject;

import java.util.Objects;

public class Cobertura {

    private int idCobertura;
    private String tipo;
    private double monto;
    private String vigencia;

    public Cobertura() {
    }

    public Cobertura(int idCobertura, String tipo, double monto, String vigencia) {
        this.idCobertura = idCobertura;
        this.tipo = tipo;
        this.monto = monto;
        this.vigencia = vigencia;
    }

    public int getIdCobertura() { return idCobertura; }
    public void setIdCobertura(int idCobertura) { this.idCobertura = idCobertura; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }

    public String getVigencia() { return vigencia; }
    public void setVigencia(String vigencia) { this.vigencia = vigencia; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cobertura)) return false;
        return idCobertura == ((Cobertura) o).idCobertura;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idCobertura);
    }

    @Override
    public String toString() {
        return tipo + " ($" + String.format("%.2f", monto) + " - " + vigencia + ")";
    }
}