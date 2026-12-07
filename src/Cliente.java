/**
 * Cliente que llega al minimarket con su pedido (carrito de compras).
 * El carrito es un arreglo de tamaño fijo con un contador de elementos.
 */
public class Cliente {

    private static final int MAX_ITEMS = 20;

    private final String nombre;
    private final ItemPedido[] carrito = new ItemPedido[MAX_ITEMS];
    private int numItems;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Agrega un producto al carrito. Si el producto ya estaba, suma la cantidad.
     * Devuelve false si el carrito está lleno.
     */
    public boolean agregarItem(Producto producto, int cantidad) {
        for (int i = 0; i < numItems; i++) {
            if (carrito[i].getProducto().getCodigo() == producto.getCodigo()) {
                carrito[i].sumarCantidad(cantidad);
                return true;
            }
        }
        if (numItems == MAX_ITEMS) {
            return false;
        }
        carrito[numItems] = new ItemPedido(producto, cantidad);
        numItems++;
        return true;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumItems() {
        return numItems;
    }

    /** Devuelve solo las posiciones ocupadas del carrito. */
    public ItemPedido[] getItems() {
        ItemPedido[] items = new ItemPedido[numItems];
        System.arraycopy(carrito, 0, items, 0, numItems);
        return items;
    }

    /** Total aproximado del carrito con los precios actuales. */
    public double getTotalEstimado() {
        double total = 0;
        for (int i = 0; i < numItems; i++) {
            total += carrito[i].getSubtotal();
        }
        return total;
    }
}
