package interfaz;
import java.util.ArrayList;
public class GestorCobros {
    private ArrayList<Cobrable> cobros = new ArrayList<>();

    public void agregar(Cobrable cobrable) {
        if (cobrable != null) {
            cobros.add(cobrable);
        }
    }

    public double calcularTotalGeneral() {
        double total = 0;
        for (Cobrable c : cobros) {
            total += c.calcularTotal();
        }
        return total;
    }

    public String generarComprobantes() {
        StringBuilder sb = new StringBuilder();
        for (Cobrable c : cobros) {
            sb.append(c.generarComprobante()).append("\n");
        }
        return sb.toString().trim();
    }
}