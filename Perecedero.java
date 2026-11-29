/**
 * Interfaz Perecedero.
 * La usan los productos que se echan a perder, solo las comidas.
 */
public interface Perecedero {
    // Devuelve true si el producto ya caducó
    boolean estaCaducado();
}