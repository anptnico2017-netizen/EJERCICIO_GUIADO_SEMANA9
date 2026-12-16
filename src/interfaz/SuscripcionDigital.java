package interfaz;

public class SuscripcionDigital implements Cobrable {
    private String cliente;
    private double precioMensual;
    private int meses;

    public SuscripcionDigital(String cliente, double precioMensual, int meses) {
        this.cliente = cliente;
        this.precioMensual = precioMensual;
        this.meses = meses;
    }

    @Override
    public double calcularTotal() {
        return precioMensual * meses;
    }

    @Override
    public String generarComprobante() {
        return "Suscripcion de " + cliente
                + " (" + meses + " meses a $" + precioMensual + ")"
                + " Total: $" + calcularTotal();
    }
}