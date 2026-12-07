/**
 * Representa un producto que se vende en el minimarket.
 * Es el dato que se guarda dentro de cada nodo de la lista enlazada.
 */
public class Producto {

    private final int codigo;
    private final String nombre;
    private final String categoria;
    private final double precio;
    private int stock;

    public Producto(int codigo, String nombre, String categoria, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    /** Resta unidades del stock cuando se realiza una venta. */
    public void descontarStock(int cantidad) {
        stock -= cantidad;
    }

    /** Devuelve unidades al stock cuando se anula una venta. */
    public void aumentarStock(int cantidad) {
        stock += cantidad;
    }

    /** Recorta un texto para que no desordene las columnas de la tabla. */
    public static String recortar(String texto, int maximo) {
        return texto.length() <= maximo ? texto : texto.substring(0, maximo - 1) + ".";
    }

    @Override
    public String toString() {
        return String.format("%-7d %-24s %-11s %8.2f %6d",
                codigo, recortar(nombre, 24), recortar(categoria, 11), precio, stock);
    }
}
