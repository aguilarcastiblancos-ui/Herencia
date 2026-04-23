/**
 * Clase base abstracta que representa una tarjeta del sistema Tu Llave.
 */
public abstract class Tarjeta {

    protected String numeroDeTarjeta;
    protected double saldo;
    protected String estado;
    protected static final double TARIFA_BASE = 3200.0;

    public Tarjeta(String numeroDeTarjeta, double saldoInicial) {
        this.numeroDeTarjeta = numeroDeTarjeta;
        this.saldo = saldoInicial;
        this.estado = "activa";
    }

    public String getNumeroDeTarjeta() { return numeroDeTarjeta; }
    public double getSaldo()           { return saldo; }
    public String getEstado()          { return estado; }

    public void recargar(double monto) {
        if (monto <= 0) {
            System.out.println("  [Error] El monto debe ser mayor a cero.");
            return;
        }
        this.saldo += monto;
        System.out.printf("  Recarga exitosa: +$%.0f | Saldo actual: $%.0f%n", monto, saldo);
    }

    public void pagarViaje() {
        if (!estado.equals("activa")) {
            System.out.println("  [Error] Tarjeta inactiva.");
            return;
        }
        if (saldo < TARIFA_BASE) {
            System.out.printf("  [Error] Saldo insuficiente ($%.0f). Requiere $%.0f%n", saldo, TARIFA_BASE);
            return;
        }
        saldo -= TARIFA_BASE;
        System.out.printf("  Viaje pagado: -$%.0f | Saldo restante: $%.0f%n", TARIFA_BASE, saldo);
    }

    public void mostrarInfo() {
        System.out.println("  Número : " + numeroDeTarjeta);
        System.out.printf("  Saldo  : $%.0f%n", saldo);
        System.out.println("  Estado : " + estado);
    }

    public abstract String getTipo();
}