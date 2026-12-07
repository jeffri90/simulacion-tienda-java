/**
 * Una venta realizada en caja (equivale a una boleta).
 * Las ventas se guardan en la pila del historial.
 */
public class Venta {

    private final int numero;
    private final String cliente;
    private final ItemPedido[] items;
    private final double total;

    public Venta(int numero, String cliente, ItemPedido[] items) {
        this.numero = numero;
        this.cliente = cliente;
        this.items = items;
        double suma = 0;
        for (ItemPedido item : items) {
            suma += item.getSubtotal();
        }
        this.total = suma;
    }

    public int getNumero() {
        return numero;
    }

    public String getCliente() {
        return cliente;
    }

    public ItemPedido[] getItems() {
        return items;
    }

    public double getTotal() {
        return total;
    }

    /** Total de unidades vendidas en esta boleta. */
    public int getUnidades() {
        int unidades = 0;
        for (ItemPedido item : items) {
            unidades += item.getCantidad();
        }
        return unidades;
    }
}
