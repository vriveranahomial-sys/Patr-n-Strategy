public class DescuentoPromocion implements EstrategiaDescuento{
    @Override
    public double calcularDescuento(double montoBase) {
        return 20.0; // Descuento fijo de S/20
    }
}
