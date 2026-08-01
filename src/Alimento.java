public class Alimento extends Producto implements Descontable {
    private String fechaCaducidad;

    public Alimento(String nombre, double precio, int stock, String fechaCaducidad) {
        super(nombre, precio, stock);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Alimento: " + getNombre() + " | Precio: $" + getPrecio() + " | Stock: " + getStock() + " unidades | Caduca: " + fechaCaducidad);
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
        double nuevoPrecio = getPrecio() - (getPrecio() * (porcentaje / 100));
        setPrecio(nuevoPrecio);
        return nuevoPrecio;
    }
}
