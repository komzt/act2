/**
 * Clase Ropa: hereda de Producto e implementa la interfaz Descontable.
 */
public class Ropa extends Producto implements Descontable {

    private String talla; // atributo propio
    private static final double IVA = 0.16;

    public Ropa(String codigo, String nombre, double precioBase, int cantidad, String talla) {
        super(codigo, nombre, precioBase, cantidad);
        this.talla = talla;
    }

    @Override
    public double calcularPrecioFinal() {
        return precioBase * (1 + IVA);
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("[ROPA] " + codigo + " - " + nombre);
        System.out.println("   Precio final: $" + String.format("%.2f", calcularPrecioFinal())
                + " | Existencia: " + cantidad + " | Talla: " + talla);
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        precioBase = precioBase - (precioBase * porcentaje / 100);
    }
}