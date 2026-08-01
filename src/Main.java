import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE INVENTARIOS ===\n");

        // Creación del inventario (Lista de Productos)
        ArrayList<Producto> inventario = new ArrayList<>();

        // Creamos una Laptop y un Alimento
        Laptop laptop1 = new Laptop("Laptop Dell", 15000.0, 5);
        Alimento alimento1 = new Alimento("Manzana Verde", 25.0, 100, "2026-12-31");

        // Agregamos los productos al inventario
        inventario.add(laptop1);
        inventario.add(alimento1);

        // Mostrar inventario inicial (Demostración de Polimorfismo)
        System.out.println("--- Inventario Inicial ---");
        for (Producto p : inventario) {
            p.mostrarDetalles();
        }

        // Aplicar un descuento usando la Interfaz Descontable
        System.out.println("\n--- Aplicando Oferta Especial ---");
        System.out.println("Precio anterior de " + alimento1.getNombre() + ": $" + alimento1.getPrecio());
        alimento1.aplicarDescuento(10.0); // 10% de descuento
        System.out.println("Precio con 10% de descuento: $" + alimento1.getPrecio());

        // Procesar una venta
        System.out.println("\n--- Procesando Venta ---");
        laptop1.vender(2);

        // Inventario final actualizado
        System.out.println("\n--- Inventario Final Actualizado ---");
        for (Producto p : inventario) {
            p.mostrarDetalles();
        }
    }
}