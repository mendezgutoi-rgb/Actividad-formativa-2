/**
 * Clase principal que ejecuta la aplicación.
 * Aquí se instancian los objetos y se prueban sus métodos.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE PRODUCTOS ===");

        // Instanciación de objetos a partir de la clase Producto (Uso de constructores)
        Producto producto1 = new Producto("Laptop Dell", 15000.0, 10);
        Producto producto2 = new Producto("Mouse Óptico", 350.0, 50);

        // Uso de métodos para mostrar la información inicial
        System.out.println("\n--- Inventario Inicial ---");
        producto1.mostrarDetalles();
        producto2.mostrarDetalles();

        // Simulación de operaciones (Llamada a métodos)
        System.out.println("\n--- Procesando Ventas ---");
        producto1.realizarVenta(2); // Vendemos 2 laptops
        producto2.realizarVenta(5); // Vendemos 5 mouses

        // Mostrar inventario actualizado para comprobar que el código funciona
        System.out.println("\n--- Inventario Actualizado ---");
        producto1.mostrarDetalles();
        producto2.mostrarDetalles();
    }
}
