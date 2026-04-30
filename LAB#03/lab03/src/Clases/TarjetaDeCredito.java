package Clases;

public class TarjetaDeCredito {

    private String titular;
    private String nombrebanco;
    private String numerotarjeta;
    private Double saldo;

    public TarjetaDeCredito() {
    }

    public TarjetaDeCredito(String nombrebanco, String numerotarjera, Double saldo) {
    }

    public boolean tienesaldo(Double saldo) {
        return this.saldo >= saldo;
    }

    public void descontar(Double saldo) {
        if (saldo <= 0) {
            System.out.println("Extracción denegada, valor inválido");
            return;
        }
        if (saldo > this.saldo) {
            System.out.println("Extracción denegada, no hay suficiente saldo");
            return;
        }
        this.saldo -= saldo;
        System.out.println("Extracción exitosa. Nuevo saldo: " + this.saldo);

        return;
    }

    public String nombretitular(){
        return this.titular;
    }

    public String toString(){
        return "TarjetaCredito{titular='" + titular + "', nombrebanco='" + nombrebanco + "', numerotarjeta='" + numerotarjeta + "', saldo=" + saldo + "}";
    }

    public String getNombrebanco() {
        return nombrebanco;
    }

    public void setNombrebanco(String nombrebanco) {
        this.nombrebanco = nombrebanco;
    }

    public String getNumerotarjeta() {
        return numerotarjeta;
    }

    public void setNumerotarjeta(String numerotarjeta) {
        this.numerotarjeta = numerotarjeta;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

}
