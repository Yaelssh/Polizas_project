package finalproject;

import java.time.LocalDate;
import java.util.Objects;

public class Pago {

    private int idPago;
    private double monto;
    private LocalDate fechaPago;
    private String metodoPago;
    private Poliza poliza;

    public Pago() {
    }

    public Pago(int idPago, double monto, LocalDate fechaPago, String metodoPago, Poliza poliza) {
        this.idPago = idPago;
        this.monto = monto;
        this.fechaPago = fechaPago;
        this.metodoPago = metodoPago;
        this.poliza = poliza;
    }

    public int getIdPago() { return idPago; }
    public void setIdPago(int idPago) { this.idPago = idPago; }

    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }

    public LocalDate getFechaPago() { return fechaPago; }
    public void setFechaPago(LocalDate fechaPago) { this.fechaPago = fechaPago; }

    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }

    public Poliza getPoliza() { return poliza; }
    public void setPoliza(Poliza poliza) { this.poliza = poliza; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pago)) return false;
        return idPago == ((Pago) o).idPago;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPago);
    }

    @Override
    public String toString() {
        return "Pago #" + idPago + " - $" + String.format("%.2f", monto);
    }
}