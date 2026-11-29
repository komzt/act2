/**
 * Clase abstracta Producto.
 * Es la clase padre o superclase de todos los productos del inventario.
 * No se pueden crear objetos de Producto directamente porque es abstracta;
 * solo sirve como molde con los atributos y métodos comunes.
 */
public abstract class Producto {

    // Atributos comunes a todos los productos, de aquí lo tomarán las clases hijas
    protected String codigo;
    protected String nombre;
    protected double precioBase;
    protected int cantidad;

    // Constructor: las clases hijas lo llaman con super...
    public Producto(String codigo, String nombre, double precioBase, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.cantidad = cantidad;
    }

    /**
     * Metodo abstracto: cada tipo de producto calcula su precio final
     * de forma diferente (impuestos, etc.). Las hijas están obligadas a implementarlo.
     */
    public abstract double calcularPrecioFinal();

    /**
     * Metodo abstracto: cada hija muestra sus propios detalles además de los comunes.
     */
    public abstract void mostrarDetalles();

    /**
     * Metodo concreto (normal): ya viene implementado y las hijas lo heredan tal cual.
     * Calcula cuánto vale en total este producto en el inventario.
     */
    public double calcularValorInventario() {
        return calcularPrecioFinal() * cantidad; // aquí ya se usa polimorfismo
    }

    // Getters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecioBase() { return precioBase; }
    public int getCantidad() { return cantidad; }
}