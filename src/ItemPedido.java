/**
 * Una línea de un pedido o de una boleta: qué producto y cuántas unidades.
 * Guarda el precio unitario del momento en que se creó, para que la boleta
 * no cambie aunque el precio del producto cambie después.
 */
public class ItemPedido {

    private final Producto producto;
    private int cantidad;
    private final double precioUnitario;

    public ItemPedido(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = producto.getPrecio();
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void sumarCantidad(int extra) {
        cantidad += extra;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public double getSubtotal() {
        return precioUnitario * cantidad;
    }
}
