public class Laptop extends Producto {

    public Laptop(String nombre, double precio, int stock) {
        super(nombre, precio, stock);
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Laptop: " + getNombre() + " | Precio: $" + getPrecio() + " | Stock: " + getStock() + " unidades");
    }
}