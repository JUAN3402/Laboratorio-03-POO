import Clases.TarjetaDeCredito;
import Clases.Posnet;
public class App {
    public static void main(String[] args) throws Exception {
        TarjetaDeCredito tarjeta = new TarjetaDeCredito();
        tarjeta.setNombrebanco("Banco Ejemplo");
        tarjeta.setNumerotarjeta("1234-5678-9012-3456");
        tarjeta.setSaldo(15000.0);

        Posnet posnet = new Posnet();
        double montoPago = 10000.0;
        int cuotas = 5;

        System.out.println("Simulación de pago:");
        System.out.println("Saldo inicial: " + tarjeta.getSaldo());
        System.out.println("Monto a pagar: " + montoPago + " en " + cuotas + " cuotas");

        boolean pagoExitoso = posnet.efectuarPago(tarjeta, montoPago, cuotas);

        if (pagoExitoso) {
            System.out.println("Pago realizado correctamente.");
            System.out.println("Saldo restante: " + tarjeta.getSaldo());
            System.out.println("Recargo aplicado: " + (montoPago * posnet.Recargo_cuota * (cuotas - 1)));
        } else {
            System.out.println("No se pudo realizar el pago.");
        }
    }
}