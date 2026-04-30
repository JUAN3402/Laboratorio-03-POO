package Clases;

public class Ticket {
    private String nombre;
    private String apellido;
    private double montoTotal;
    private double montoCuota;

    public Ticket(String nombreCompleto, double montoTotal, double montoCuota) {
        String[] partes = nombreCompleto.split(" ");
        this.nombre = partes[0];
        this.apellido = partes[1];
        this.montoTotal = montoTotal;
        this.montoCuota = montoCuota;
    }

    @Override
    public String toString() {
        return "Cliente: " + nombre + " " + apellido +
                "\nTotal: $" + montoTotal +
                "\nCuotas: $" + montoCuota;
    }
}