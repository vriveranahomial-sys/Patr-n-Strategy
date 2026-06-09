public class Venta {

    private double montoBase;
    private EstrategiaDescuento estrategia;

    public Venta(double montoBase, EstrategiaDescuento estrategia) {
        this.montoBase = montoBase;
        this.estrategia = estrategia;
    }

    public void setEstrategia(EstrategiaDescuento estrategia) {
        this.estrategia = estrategia;
    }

    public double calcularTotal() {
        double descuento = estrategia.calcularDescuento(montoBase);
        double total = montoBase - descuento;

        System.out.printf("Subtotal: S/%.2f | Descuento: S/%.2f | Total: S/%.2f\n", montoBase, descuento, total);

        return total;
    }
}
