public class Main {

    //PATRÓN ELEGIDO: Strategy (Comportamiento)
    //JUSTIFICACIÓN: Encapsula los diferentes algoritmos de cálculo de descuentos en clases intercambiables
    // que implementan una interfaz común. Esto permite variar las estrategias de descuento en tiempo de
    // ejecución dentro de la clase Venta sin utilizar condicionales anidados (if/else) ni modificar el contexto.
    public static void main(String[] args) {
        System.out.println("=== CASO 2: SISTEMA DE DESCUENTOS EN VENTAS (STRATEGY) ===");

        // Crear instancias de las estrategias disponibles
        EstrategiaDescuento regular = new DescuentoRegular();
        EstrategiaDescuento vip = new DescuentoVIP();
        EstrategiaDescuento promocion = new DescuentoPromocion();

        // 1. Venta 1: Cliente Regular
        System.out.print("Venta 1 (Regular): ");
        Venta venta1 = new Venta(100.0, regular);
        venta1.calcularTotal();

        // 2. Venta 2: Cliente VIP
        System.out.print("Venta 2 (VIP): ");
        Venta venta2 = new Venta(200.0, vip);
        venta2.calcularTotal();

        // 3. Venta 3: Temporada de Promoción (Fijo S/20)
        System.out.print("Venta 3 (Promoción): ");
        Venta venta3 = new Venta(150.0, promocion);
        venta3.calcularTotal();

        // 4. Venta 4: Demostración de cambio de estrategia en tiempo de ejecución
        System.out.println("\n--- Venta 4: Demostración de dinamismo en ejecución ---");
        Venta ventaDinamica = new Venta(500.0, regular);
        System.out.print("Aplicando descuento Regular incial: ");
        ventaDinamica.calcularTotal();

        // El cliente se vuelve VIP o cambia la campaña activa
        System.out.println(">> El contexto de la venta cambia a perfil VIP...");
        ventaDinamica.setEstrategia(vip);
        System.out.print("Resultado con nueva estrategia VIP: ");
        ventaDinamica.calcularTotal();
    }
}
