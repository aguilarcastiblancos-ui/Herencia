/**
 * Tarjeta para usuarios con beneficios sociales.
 * Tarifa reducida 50% con límite de 2 viajes subsidiados por día.
 */
public class TarjetaSubsidio extends Tarjeta {

    private final String tipoSubsidio;
    private int viajesSubsidiadosHoy;
    private static final int    LIMITE_DIARIO    = 2;
    private static final double TARIFA_SUBSIDIADA = TARIFA_BASE * 0.50;

    public TarjetaSubsidio(String numeroDeTarjeta, double saldoInicial, String tipoSubsidio) {
        super(numeroDeTarjeta, saldoInicial);
        this.tipoSubsidio = tipoSubsidio;
        this.viajesSubsidiadosHoy = 0;
    }

    @Override
    public void pagarViaje() {
        if (!estado.equals("activa")) {
            System.out.println("  [Error] Tarjeta inactiva.");
            return;
        }

        double tarifa;
        String mensaje;

        if (viajesSubsidiadosHoy < LIMITE_DIARIO) {
            tarifa = TARIFA_SUBSIDIADA;
            viajesSubsidiadosHoy++;
            mensaje = "[Subsidio] Tarifa reducida 50%. Viajes subsidiados restantes hoy: "
                      + (LIMITE_DIARIO - viajesSubsidiadosHoy);
        } else {
            tarifa = TARIFA_BASE;
            mensaje = "[Subsidio] Límite diario alcanzado. Tarifa completa.";
        }

        if (saldo < tarifa) {
            System.out.printf("  [Error] Saldo insuficiente ($%.0f). Requiere $%.0f%n", saldo, tarifa);
            return;
        }

        saldo -= tarifa;
        System.out.printf("  %s%n  Cobrado: -$%.0f | Saldo restante: $%.0f%n", mensaje, tarifa, saldo);
    }

    public void reiniciarContadorDiario() {
        viajesSubsidiadosHoy = 0;
        System.out.println("  [Subsidio] Contador diario reiniciado.");
    }

    @Override
    public void mostrarInfo() {
        System.out.println("  Tipo      : " + getTipo());
        super.mostrarInfo();
        System.out.println("  Subsidio  : " + tipoSubsidio);
        System.out.printf("  Beneficio : 50%% de descuento (máx %d viajes/día)%n", LIMITE_DIARIO);
    }

    @Override
    public String getTipo() { return "Tarjeta Subsidio"; }
}