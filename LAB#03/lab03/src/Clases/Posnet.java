package Clases;

public class Posnet {


    int cuota;
    int min_cuota = 1;
    int max_cuota = 6; 

    public final Double Recargo_cuota = 0.03;

    private boolean datosvalidos (TarjetaDeCredito tarjetacredito, double monto, int cuotas){
        boolean tarjetaValida = tarjetacredito.getNumerotarjeta() != null;
        boolean montovalido = monto > 0;
        boolean cuotavalida = cuotas > min_cuota && cuotas <= max_cuota;
        return tarjetaValida && montovalido && cuotavalida;
    }

    public boolean efectuarPago(TarjetaDeCredito tarjetacredito, double monto, int cuotas) {
        if (!datosvalidos(tarjetacredito, monto, cuotas)) {
            System.out.println("Datos inválidos para efectuar el pago");
            return false;
        }
        double montoConRecargo = calcularRecargosCuotas(monto, cuotas);
        if (tarjetacredito.tienesaldo(montoConRecargo)) {
            tarjetacredito.descontar(montoConRecargo);
            System.out.println("Pago efectuado exitosamente");
            return true;
        } else {
            System.out.println("Saldo insuficiente en la tarjeta");
            return false;
        }
    }

    public double calcularRecargosCuotas(double monto, int cuotas) {
        double recargo = monto * Recargo_cuota * (cuotas-1);
        return monto + recargo;
    }

}