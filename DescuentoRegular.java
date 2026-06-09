public class DescuentoRegular implements EstrategiaDescuento{
    @Override
    public double calcularDescuento(double montoBase) {
        return montoBase * 0.05; // 5% de descuento
    }
}
