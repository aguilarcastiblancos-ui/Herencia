/**
 * Tarjeta de usuario registrado. Aplica 10% de descuento por viaje.
 */
public class TarjetaPersonalizada extends Tarjeta {

    private final String nombreTitular;
    private static final double DESCUENTO = 0.10;

    public TarjetaPersonalizada(String numeroDeTarjeta, double saldoInicial, String nombreTitular) {
        super(numeroDeTarjeta, saldoInicial);
        this.nombreTitular = nombreTitular;
    }

    @Override
    public void pagarViaje() {
        if (!estado.equals("activa")) {
            System.out.println("  [Error] Tarjeta inactiva.");
            return;
        }
        double tarifa = TARIFA_BASE * (1 - DESCUENTO);
        if (saldo < tarifa) {
            System.out.printf("  [Error] Saldo insuficiente ($%.0f). Requiere $%.0f%n", saldo, tarifa);
            return;
        }
        saldo -= tarifa;
        System.out.printf("  [Personalizada] Descuento 10%% aplicado: -$%.0f | Saldo: $%.0f%n", tarifa, saldo);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("  Tipo      : " + getTipo());
        super.mostrarInfo();
        System.out.println("  Titular   : " + nombreTitular);
        System.out.println("  Beneficio : 10% de descuento por viaje");
    }

    @Override
    public String getTipo() { return "Tarjeta Personalizada"; }
}