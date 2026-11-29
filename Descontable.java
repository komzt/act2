/**
 * Interfaz Descontable.
 * Define un comportamiento que no todos los productos tienen:
 * solo los que se pueden rebaja, ropa y electrónicos.
 */
public interface Descontable {
    // Recibe el porcentaje de descuento (ej. 10 para 10%)
    void aplicarDescuento(double porcentaje);
}