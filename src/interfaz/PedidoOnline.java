package interfaz;

public class PedidoOnline implements Cobrable, Descontable {
    private String numero;
    private double subtotal;
    private double costoEnvio;

    public PedidoOnline(String numero, double subtotal, double costoEnvio) {
        this.numero = numero;
        this.subtotal = subtotal;
        this.costoEnvio = costoEnvio;
    }

    @Override
    public double calcularTotal() {
        return subtotal + costoEnvio;
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
        double totalActual = calcularTotal();
        if (porcentaje <= 0) {
            return totalActual;
        }
        if (porcentaje >= 100) {
            return 0;
        }
        return totalActual - (totalActual * (porcentaje / 100.0));
    }

    @Override
    public String generarComprobante() {
        return "Pedido #" + numero
                + " Subtotal: $" + subtotal
                + " Envio: $" + costoEnvio
                + " Total: $" + calcularTotal();
    }
}