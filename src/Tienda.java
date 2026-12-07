/**
 * Lógica del negocio del minimarket.
 *
 * Reúne las tres estructuras principales:
 *  - inventario : lista enlazada de productos
 *  - colaCaja   : cola de clientes esperando ser atendidos
 *  - historial  : pila de ventas realizadas
 * y aplica los algoritmos de ordenamiento y búsqueda sobre el inventario.
 */
public class Tienda {

    public static final int STOCK_MINIMO = 5;

    private final String nombre;
    private final ListaProductos inventario = new ListaProductos();
    private final ColaClientes colaCaja = new ColaClientes();
    private final PilaVentas historial = new PilaVentas();
    private int contadorVentas = 0;

    public Tienda(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    /** Productos de ejemplo para que el sistema arranque con datos. */
    public void cargarDatosIniciales() {
        agregarProducto(new Producto(1050, "Arroz extra 1 kg", "Abarrotes", 4.20, 40));
        agregarProducto(new Producto(1003, "Azucar rubia 1 kg", "Abarrotes", 3.80, 35));
        agregarProducto(new Producto(2010, "Leche evaporada 400 g", "Lacteos", 3.50, 60));
        agregarProducto(new Producto(1120, "Aceite vegetal 1 L", "Abarrotes", 9.90, 18));
        agregarProducto(new Producto(3005, "Gaseosa 1.5 L", "Bebidas", 6.50, 24));
        agregarProducto(new Producto(2045, "Yogur de fresa 1 L", "Lacteos", 7.20, 4));
        agregarProducto(new Producto(4001, "Detergente 900 g", "Limpieza", 12.50, 15));
        agregarProducto(new Producto(1088, "Fideos spaghetti 500 g", "Abarrotes", 3.10, 50));
        agregarProducto(new Producto(3020, "Agua mineral 625 ml", "Bebidas", 1.80, 80));
        agregarProducto(new Producto(5002, "Pan de molde", "Panaderia", 8.40, 3));
        agregarProducto(new Producto(4030, "Jabon de tocador", "Limpieza", 2.60, 30));
        agregarProducto(new Producto(2001, "Mantequilla 200 g", "Lacteos", 6.90, 12));
    }

    // ------------------------------------------------------------------
    // INVENTARIO (lista enlazada)
    // ------------------------------------------------------------------

    public boolean agregarProducto(Producto producto) {
        return inventario.agregar(producto);
    }

    public Producto eliminarProducto(int codigo) {
        return inventario.eliminar(codigo);
    }

    public int getCantidadProductos() {
        return inventario.getTamano();
    }

    /** Ordena una copia por código (inserción) y aplica búsqueda binaria. */
    public Producto buscarPorCodigo(int codigo) {
        Producto[] ordenados = inventario.aArreglo();
        Ordenamiento.insercionPorCodigo(ordenados);
        int posicion = Busqueda.binariaPorCodigo(ordenados, codigo);
        return posicion == -1 ? null : ordenados[posicion];
    }

    /** Búsqueda secuencial por nombre sobre la lista enlazada. */
    public Producto[] buscarPorNombre(String texto) {
        return inventario.buscarPorNombre(texto);
    }

    public Producto[] listarEnOrdenDeRegistro() {
        return inventario.aArreglo();
    }

    public Producto[] listarPorPrecio() {
        Producto[] arreglo = inventario.aArreglo();
        Ordenamiento.burbujaPorPrecio(arreglo);
        return arreglo;
    }

    public Producto[] listarPorStock() {
        Producto[] arreglo = inventario.aArreglo();
        Ordenamiento.insercionPorStock(arreglo);
        return arreglo;
    }

    public Producto[] listarPorNombre() {
        Producto[] arreglo = inventario.aArreglo();
        Ordenamiento.quickSortPorNombre(arreglo);
        return arreglo;
    }

    /** Productos con menos unidades que el stock mínimo (para reponer). */
    public Producto[] productosConStockBajo() {
        Producto[] todos = listarPorStock();
        int cantidad = 0;
        while (cantidad < todos.length && todos[cantidad].getStock() < STOCK_MINIMO) {
            cantidad++;
        }
        Producto[] bajos = new Producto[cantidad];
        System.arraycopy(todos, 0, bajos, 0, cantidad);
        return bajos;
    }

    public double valorInventario() {
        return inventario.valorInventario();
    }

    // ------------------------------------------------------------------
    // CAJA (cola de clientes)
    // ------------------------------------------------------------------

    public void ponerEnCola(Cliente cliente) {
        colaCaja.encolar(cliente);
    }

    public boolean colaVacia() {
        return colaCaja.estaVacia();
    }

    public int getClientesEnCola() {
        return colaCaja.getTamano();
    }

    public Cliente verSiguienteCliente() {
        return colaCaja.verFrente();
    }

    public Cliente[] verCola() {
        return colaCaja.aArreglo();
    }

    /**
     * Atiende al cliente del frente de la cola:
     *  1. Lo saca de la cola (desencolar).
     *  2. Por cada producto de su pedido verifica que exista y que haya stock
     *     (decisión). Si hay, descuenta el stock; si no, lo anota en avisos.
     *  3. Si vendió algo, crea la boleta y la apila en el historial.
     * Devuelve la venta realizada, o null si no se pudo vender nada.
     */
    public Venta atenderSiguienteCliente(StringBuilder avisos) {
        Cliente cliente = colaCaja.desencolar();
        if (cliente == null) {
            return null;
        }

        ItemPedido[] pedido = cliente.getItems();
        ItemPedido[] vendidos = new ItemPedido[pedido.length];
        int numVendidos = 0;

        for (ItemPedido item : pedido) {
            Producto producto = inventario.buscarPorCodigo(item.getProducto().getCodigo());
            if (producto == null) {
                avisos.append("  [!] ").append(item.getProducto().getNombre())
                      .append(": ya no esta en el inventario.\n");
            } else if (producto.getStock() < item.getCantidad()) {
                avisos.append("  [!] ").append(producto.getNombre())
                      .append(": stock insuficiente (pidio ").append(item.getCantidad())
                      .append(", hay ").append(producto.getStock()).append(").\n");
            } else {
                producto.descontarStock(item.getCantidad());
                vendidos[numVendidos] = new ItemPedido(producto, item.getCantidad());
                numVendidos++;
            }
        }

        if (numVendidos == 0) {
            return null;
        }

        ItemPedido[] lineasBoleta = new ItemPedido[numVendidos];
        System.arraycopy(vendidos, 0, lineasBoleta, 0, numVendidos);

        contadorVentas++;
        Venta venta = new Venta(contadorVentas, cliente.getNombre(), lineasBoleta);
        historial.apilar(venta);
        return venta;
    }

    // ------------------------------------------------------------------
    // HISTORIAL (pila de ventas)
    // ------------------------------------------------------------------

    public Venta[] verHistorial() {
        return historial.aArreglo();
    }

    public int getCantidadVentas() {
        return historial.getTamano();
    }

    public double totalVendido() {
        return historial.totalVendido();
    }

    /**
     * Anula la última venta: la saca de la cima de la pila y devuelve las
     * unidades al inventario.
     */
    public Venta deshacerUltimaVenta() {
        Venta venta = historial.desapilar();
        if (venta == null) {
            return null;
        }
        for (ItemPedido item : venta.getItems()) {
            Producto producto = inventario.buscarPorCodigo(item.getProducto().getCodigo());
            if (producto != null) {
                producto.aumentarStock(item.getCantidad());
            }
        }
        return venta;
    }
}
