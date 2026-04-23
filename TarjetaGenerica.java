/**
 * Tarjeta sin registro. No tiene beneficios. Paga tarifa completa.
 */
public class TarjetaGenerica extends Tarjeta {

    public TarjetaGenerica(String numeroDeTarjeta, double saldoInicial) {
        super(numeroDeTarjeta, saldoInicial);
    }

    @Override
    public void pagarViaje() {
        System.out.println("  [Generica] Sin beneficios. Tarifa completa.");
        super.pagarViaje();
    }

    @Override
    public void mostrarInfo() {
        System.out.println("  Tipo      : " + getTipo());
        super.mostrarInfo();
        System.out.println("  Beneficio : Ninguno");
    }

    @Override
    public String getTipo() { return "Tarjeta Generica"; }
}