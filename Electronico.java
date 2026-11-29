/**
 * Clase Electronico: hereda de Producto (herencia con "extends")
 * e implementa la interfaz Descontable.
 */
public class Electronico extends Producto implements Descontable {

    private int garantiaMeses; // atributo propio de esta clase hija
    private static final double IVA = 0.16; // 16% de IVA

    public Electronico(String codigo, String nombre, double precioBase, int cantidad, int garantiaMeses) {
        super(codigo, nombre, precioBase, cantidad); // llama al constructor del padre
        this.garantiaMeses = garantiaMeses;
    }

    // Implementación del método abstracto del padre
    @Override
    public double calcularPrecioFinal() {
        return precioBase * (1 + IVA);
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("[ELECTRÓNICO] " + codigo + " - " + nombre);
        System.out.println("   Precio final: $" + String.format("%.2f", calcularPrecioFinal())
                + " | Existencia: " + cantidad + " | Garantía: " + garantiaMeses + " meses");
    }

    // Implementación del método de la interfaz Descontable
    @Override
    public void aplicarDescuento(double porcentaje) {
        precioBase = precioBase - (precioBase * porcentaje / 100);
    }
}
