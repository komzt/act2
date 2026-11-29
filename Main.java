import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Programa principal: aquí se demuestra el polimorfismo.
 * La lista es de tipo Producto, pero guarda objetos de las subclases.
 */
public class Main {
    public static void main(String[] args) {

        // 1. Lista de tipo Producto (la clase padre) con objetos de las hijas
        ArrayList<Producto> inventario = new ArrayList<>();
        inventario.add(new Electronico("E001", "Laptop", 12000.00, 5, 12));
        inventario.add(new Electronico("E002", "Audífonos", 800.00, 20, 6));
        inventario.add(new Alimento("A001", "Leche entera 1L", 28.50, 40, LocalDate.now().plusDays(10)));
        inventario.add(new Alimento("A002", "Yogurt natural", 15.00, 25, LocalDate.now().minusDays(2)));
        inventario.add(new Ropa("R001", "Playera deportiva", 250.00, 30, "M"));
        inventario.add(new Ropa("R002", "Chamarra", 900.00, 10, "L"));

        // 2. POLIMORFISMO: el mismo método mostrarDetalles() se comporta distinto
        System.out.println("===== INVENTARIO COMPLETO =====");
        for (Producto p : inventario) {
            p.mostrarDetalles(); // Java decide en tiempo de ejecución cuál versión usar
        }

        // 3. Polimorfismo con calcularValorInventario()
        System.out.println("\n===== VALOR DEL INVENTARIO POR PRODUCTO =====");
        double total = 0;
        for (Producto p : inventario) {
            double valor = p.calcularValorInventario();
            System.out.println(p.getNombre() + ": $" + String.format("%.2f", valor));
            total += valor;
        }
        System.out.println("VALOR TOTAL DEL INVENTARIO: $" + String.format("%.2f", total));

        // 4. Uso de las interfaces: aplicar descuento solo a los que son Descontable
        System.out.println("\n===== APLICANDO 10% DE DESCUENTO =====");
        for (Producto p : inventario) {
            if (p instanceof Descontable) {
                ((Descontable) p).aplicarDescuento(10);
                System.out.println("Descuento aplicado a: " + p.getNombre()
                        + " -> nuevo precio final $" + String.format("%.2f", p.calcularPrecioFinal()));
            }
        }

        // 5. Revisar caducidad solo en los que son Perecedero
        System.out.println("\n===== REVISIÓN DE CADUCIDAD =====");
        for (Producto p : inventario) {
            if (p instanceof Perecedero) {
                Perecedero per = (Perecedero) p;
                System.out.println(p.getNombre() + " -> " + (per.estaCaducado() ? "CADUCADO" : "En buen estado"));
            }
        }
    }
}
