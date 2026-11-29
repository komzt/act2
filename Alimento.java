import java.time.LocalDate;

/**
 * Clase Alimento: hereda de Producto e implementa la interfaz Perecedero.
 */
public class Alimento extends Producto implements Perecedero {

    private LocalDate fechaCaducidad; // atributo propio

    public Alimento(String codigo, String nombre, double precioBase, int cantidad, LocalDate fechaCaducidad) {
        super(codigo, nombre, precioBase, cantidad);
        this.fechaCaducidad = fechaCaducidad;
    }

    // Aquí el precio final es igual al base (supuse que son alimentos básicos sin IVA)
    @Override
    public double calcularPrecioFinal() {
        return precioBase;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("[ALIMENTO] " + codigo + " - " + nombre);
        System.out.println("   Precio final: $" + String.format("%.2f", calcularPrecioFinal())
                + " | Existencia: " + cantidad + " | Caduca: " + fechaCaducidad
                + (estaCaducado() ? " (¡CADUCADO!)" : ""));
    }

    // Implementación del método de la interfaz Perecedero
    @Override
    public boolean estaCaducado() {
        return fechaCaducidad.isBefore(LocalDate.now());
    }
}
