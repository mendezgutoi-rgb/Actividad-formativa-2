/**
 * Clase que representa un Producto en el sistema de gestión.
 * Cumple con los conceptos de POO: Atributos, Constructor y Métodos.
 */
public class Producto {
    // Atributos de la clase (encapsulados con private)
    private String nombre;
    private double precio;
    private int cantidadStock;

    // Constructor: Permite inicializar los objetos con sus datos
    public Producto(String nombre, double precio, int cantidadStock) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadStock = cantidadStock;
    }

    // Método para mostrar la información del producto
    public void mostrarDetalles() {
        System.out.println("Producto: " + nombre + " | Precio: $" + precio + " | Stock: " + cantidadStock + " unidades.");
    }

    // Método para simular una venta (reduce el stock)
    public void realizarVenta(int cantidad) {
        if (cantidad <= cantidadStock) {
            cantidadStock -= cantidad; // Resta la cantidad vendida
            System.out.println("Venta exitosa de " + cantidad + " unidades de " + nombre);
        } else {
            System.out.println("Error: No hay suficiente stock de " + nombre);
        }
    }

    // Métodos Getters y Setters (Para acceder y modificar los atributos de forma segura)
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getCantidadStock() { return cantidadStock; }
    public void setCantidadStock(int cantidadStock) { this.cantidadStock = cantidadStock; }
}