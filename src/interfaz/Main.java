package interfaz;

public class Main {
    public static void main(String[] args) {
        Cobrable c1 = new PedidoOnline("O-10", 100, 8);
        Cobrable c2 = new SuscripcionDigital("Alex", 12, 3);

        GestorCobros gestor = new GestorCobros();
        gestor.agregar(c1);
        gestor.agregar(c2);

        System.out.println(gestor.generarComprobantes());
        System.out.println("Total: " + gestor.calcularTotalGeneral());

        PedidoOnline pedido = new PedidoOnline("P-11", 80, 5);
        System.out.println("Con el descuento: " + pedido.aplicarDescuento(10));
    }
}