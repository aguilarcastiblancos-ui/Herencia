/**
 * Clase principal. Crea tarjetas, simula recargas y pagos,
 * y demuestra polimorfismo con un arreglo de tipo Tarjeta[].
 */
public class SistemaTuLlave {

    public static void main(String[] args) {

        System.out.println("=== SISTEMA TU LLAVE - BOGOTÁ ===\n");

        // 1. Crear los tres tipos de tarjeta
        TarjetaGenerica      generica      = new TarjetaGenerica("TG-001", 10000);
        TarjetaPersonalizada personalizada = new TarjetaPersonalizada("TP-002", 15000, "Laura Martínez");
        TarjetaSubsidio      subsidio      = new TarjetaSubsidio("TS-003", 8000, "Adulto Mayor");

        // Mostrar información inicial
        System.out.println("--- Tarjetas creadas ---");
        generica.mostrarInfo();      System.out.println();
        personalizada.mostrarInfo(); System.out.println();
        subsidio.mostrarInfo();

        // 2. Simular recargas
        System.out.println("\n--- Recargas ---");
        generica.recargar(5000);
        personalizada.recargar(20000);
        subsidio.recargar(-500);   // intento inválido

        // 3. Simular pagos de viaje
        System.out.println("\n--- Pagos individuales ---");
        generica.pagarViaje();       // $3.200 completo
        personalizada.pagarViaje();  // $2.880 (10% dto)
        subsidio.pagarViaje();       // $1.600 (50% subsidio - viaje 1)
        subsidio.pagarViaje();       // $1.600 (50% subsidio - viaje 2)
        subsidio.pagarViaje();       // $3.200 (límite agotado)

        // 4. POLIMORFISMO: mismo método, comportamiento distinto según el objeto
        System.out.println("\n--- Polimorfismo: Tarjeta[] ---");
        Tarjeta[] tarjetas = { generica, personalizada, subsidio };

        for (Tarjeta t : tarjetas) {
            System.out.println(">> " + t.getTipo() + " [" + t.getNumeroDeTarjeta() + "]");
            t.pagarViaje();  // Java resuelve en tiempo de ejecución qué pagarViaje() invocar
            System.out.println();
        }

        // 5. Saldos finales
        System.out.println("--- Saldos finales ---");
        for (Tarjeta t : tarjetas) {
            System.out.printf("  %-25s [%s]  $%.0f%n", t.getTipo(), t.getNumeroDeTarjeta(), t.getSaldo());
        }
    }
}