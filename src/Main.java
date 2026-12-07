import java.util.Locale;

/**
 * SIMULACIÓN ALGORÍTMICA DE PROCESOS EMPRESARIALES EN JAVA
 * Sistema de gestión de ventas del "Minimarket El Ahorro".
 *
 * Clase principal: muestra los menús en consola, lee las opciones del usuario
 * y llama a la lógica del negocio (clase Tienda).
 *
 * Estructuras y algoritmos usados:
 *  - Lista enlazada  -> inventario de productos         (ListaProductos)
 *  - Cola            -> clientes esperando en caja      (ColaClientes)
 *  - Pila            -> historial de ventas / deshacer  (PilaVentas)
 *  - Burbuja, Inserción, Quicksort -> ordenar productos (Ordenamiento)
 *  - Búsqueda binaria y secuencial -> buscar productos  (Busqueda, ListaProductos)
 *  - Recursividad    -> quicksort, búsqueda binaria y valor del inventario
 *
 * Los textos de la consola se escriben sin tildes para que se vean bien en
 * cualquier terminal o IDE.
 */
public class Main {

    private static final String LINEA = "------------------------------------------------------------";
    private static final String DOBLE = "============================================================";

    private static final Tienda tienda = new Tienda("MINIMARKET EL AHORRO");

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);      // usar punto decimal en los precios
        tienda.cargarDatosIniciales();

        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = Entrada.leerEntero("Elija una opcion: ");
            switch (opcion) {
                case 1:
                    agregarProducto();
                    break;
                case 2:
                    menuBuscar();
                    break;
                case 3:
                    menuMostrar();
                    break;
                case 4:
                    eliminarProducto();
                    break;
                case 5:
                    menuCaja();
                    break;
                case 6:
                    menuHistorial();
                    break;
                case 7:
                    mostrarReportes();
                    break;
                case 0:
                    System.out.println();
                    System.out.println("Gracias por usar el sistema. Hasta pronto!");
                    break;
                default:
                    System.out.println("  [!] Opcion no valida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }

    // ------------------------------------------------------------------
    // MENÚ PRINCIPAL
    // ------------------------------------------------------------------

    private static void mostrarMenuPrincipal() {
        System.out.println();
        System.out.println(DOBLE);
        System.out.println("        " + tienda.getNombre() + "  -  SISTEMA DE VENTAS");
        System.out.println(DOBLE);
        System.out.println("  1. Agregar producto");
        System.out.println("  2. Buscar producto");
        System.out.println("  3. Mostrar productos");
        System.out.println("  4. Eliminar producto");
        System.out.println("  5. Atencion en caja (cola de clientes)");
        System.out.println("  6. Historial de ventas (pila)");
        System.out.println("  7. Reportes");
        System.out.println("  0. Salir");
        System.out.println(LINEA);
    }

    private static void titulo(String texto) {
        System.out.println();
        System.out.println(">> " + texto);
        System.out.println(LINEA);
    }

    // ------------------------------------------------------------------
    // 1. AGREGAR
    // ------------------------------------------------------------------

    private static void agregarProducto() {
        titulo("AGREGAR PRODUCTO");
        int codigo = Entrada.leerEnteroMinimo("Codigo (numero mayor a 0): ", 1);
        if (tienda.buscarPorCodigo(codigo) != null) {
            System.out.println("  [!] Ya existe un producto con el codigo " + codigo + ".");
            return;
        }
        String nombre = Entrada.leerTexto("Nombre: ");
        String categoria = Entrada.leerTexto("Categoria: ");
        double precio = Entrada.leerDecimalPositivo("Precio ($): ");
        int stock = Entrada.leerEnteroMinimo("Stock inicial: ", 0);

        tienda.agregarProducto(new Producto(codigo, nombre, categoria, precio, stock));
        System.out.println("  [OK] Producto registrado. Total de productos: "
                + tienda.getCantidadProductos());
    }

    // ------------------------------------------------------------------
    // 2. BUSCAR
    // ------------------------------------------------------------------

    private static void menuBuscar() {
        titulo("BUSCAR PRODUCTO");
        System.out.println("  1. Por codigo  (busqueda binaria)");
        System.out.println("  2. Por nombre  (busqueda secuencial)");
        int opcion = Entrada.leerEntero("Opcion: ");

        if (opcion == 1) {
            int codigo = Entrada.leerEntero("Codigo a buscar: ");
            Producto producto = tienda.buscarPorCodigo(codigo);
            if (producto == null) {
                System.out.println("  [!] No existe un producto con el codigo " + codigo + ".");
            } else {
                imprimirTabla(new Producto[]{producto});
            }
            System.out.println("  Busqueda binaria: " + Busqueda.getPasos()
                    + " comparacion(es) entre " + tienda.getCantidadProductos() + " productos.");
        } else if (opcion == 2) {
            String texto = Entrada.leerTexto("Nombre o parte del nombre: ");
            Producto[] encontrados = tienda.buscarPorNombre(texto);
            if (encontrados.length == 0) {
                System.out.println("  [!] Ningun producto contiene \"" + texto + "\".");
            } else {
                imprimirTabla(encontrados);
            }
        } else {
            System.out.println("  [!] Opcion no valida.");
        }
    }

    // ------------------------------------------------------------------
    // 3. MOSTRAR
    // ------------------------------------------------------------------

    private static void menuMostrar() {
        titulo("MOSTRAR PRODUCTOS");
        System.out.println("  1. En orden de registro       (recorrido de la lista enlazada)");
        System.out.println("  2. Por precio, menor a mayor  (metodo burbuja)");
        System.out.println("  3. Por stock, menor a mayor   (metodo de insercion)");
        System.out.println("  4. Por nombre, A-Z            (quicksort recursivo)");
        int opcion = Entrada.leerEntero("Opcion: ");

        Producto[] productos;
        String metodo;
        switch (opcion) {
            case 1:
                productos = tienda.listarEnOrdenDeRegistro();
                metodo = null;
                break;
            case 2:
                productos = tienda.listarPorPrecio();
                metodo = "Burbuja";
                break;
            case 3:
                productos = tienda.listarPorStock();
                metodo = "Insercion";
                break;
            case 4:
                productos = tienda.listarPorNombre();
                metodo = "Quicksort";
                break;
            default:
                System.out.println("  [!] Opcion no valida.");
                return;
        }

        if (productos.length == 0) {
            System.out.println("  El inventario esta vacio.");
            return;
        }
        System.out.println();
        imprimirTabla(productos);
        if (metodo != null) {
            System.out.println("  " + metodo + ": " + Ordenamiento.getComparaciones()
                    + " comparaciones para ordenar " + productos.length + " productos.");
        }
    }

    // ------------------------------------------------------------------
    // 4. ELIMINAR
    // ------------------------------------------------------------------

    private static void eliminarProducto() {
        titulo("ELIMINAR PRODUCTO");
        int codigo = Entrada.leerEntero("Codigo del producto a eliminar: ");
        Producto producto = tienda.buscarPorCodigo(codigo);
        if (producto == null) {
            System.out.println("  [!] No existe un producto con el codigo " + codigo + ".");
            return;
        }
        imprimirTabla(new Producto[]{producto});
        String respuesta = Entrada.leerTexto("Confirma la eliminacion? (S/N): ");
        if (respuesta.equalsIgnoreCase("S")) {
            tienda.eliminarProducto(codigo);
            System.out.println("  [OK] Producto eliminado. Quedan "
                    + tienda.getCantidadProductos() + " productos.");
        } else {
            System.out.println("  Operacion cancelada.");
        }
    }

    // ------------------------------------------------------------------
    // 5. CAJA (COLA)
    // ------------------------------------------------------------------

    private static void menuCaja() {
        titulo("ATENCION EN CAJA  -  clientes en cola: " + tienda.getClientesEnCola());
        System.out.println("  1. Llega un cliente con su pedido  (encolar)");
        System.out.println("  2. Atender al siguiente cliente    (desencolar)");
        System.out.println("  3. Ver la cola de clientes");
        int opcion = Entrada.leerEntero("Opcion: ");

        switch (opcion) {
            case 1:
                registrarCliente();
                break;
            case 2:
                atenderCliente();
                break;
            case 3:
                verCola();
                break;
            default:
                System.out.println("  [!] Opcion no valida.");
        }
    }

    private static void registrarCliente() {
        String nombre = Entrada.leerTexto("Nombre del cliente: ");
        Cliente cliente = new Cliente(nombre);
        System.out.println("Ingrese los productos del pedido (codigo 0 para terminar):");

        while (true) {
            int codigo = Entrada.leerEntero("  Codigo: ");
            if (codigo == 0) {
                break;
            }
            Producto producto = tienda.buscarPorCodigo(codigo);
            if (producto == null) {
                System.out.println("  [!] El codigo " + codigo + " no existe.");
                continue;
            }
            int cantidad = Entrada.leerEnteroMinimo("  Cantidad de " + producto.getNombre() + ": ", 1);
            if (!cliente.agregarItem(producto, cantidad)) {
                System.out.println("  [!] El carrito esta lleno.");
                break;
            }
        }

        if (cliente.getNumItems() == 0) {
            System.out.println("  [!] El cliente no eligio productos; no se agrego a la cola.");
            return;
        }
        tienda.ponerEnCola(cliente);
        System.out.printf("  [OK] %s se formo en la cola (posicion %d). Total estimado: $ %.2f%n",
                nombre, tienda.getClientesEnCola(), cliente.getTotalEstimado());
    }

    private static void atenderCliente() {
        if (tienda.colaVacia()) {
            System.out.println("  No hay clientes esperando en la cola.");
            return;
        }
        Cliente cliente = tienda.verSiguienteCliente();
        System.out.println("Atendiendo a: " + cliente.getNombre());

        StringBuilder avisos = new StringBuilder();
        Venta venta = tienda.atenderSiguienteCliente(avisos);
        System.out.print(avisos);

        if (venta == null) {
            System.out.println("  [!] No se pudo vender ningun producto a " + cliente.getNombre() + ".");
        } else {
            imprimirBoleta(venta);
        }
        System.out.println("  Clientes que siguen en cola: " + tienda.getClientesEnCola());
    }

    private static void verCola() {
        Cliente[] cola = tienda.verCola();
        if (cola.length == 0) {
            System.out.println("  La cola esta vacia.");
            return;
        }
        System.out.println("  FRENTE (siguiente en ser atendido)");
        for (int i = 0; i < cola.length; i++) {
            System.out.printf("  %d. %-20s %2d producto(s)   $ %8.2f%n",
                    i + 1, cola[i].getNombre(), cola[i].getNumItems(), cola[i].getTotalEstimado());
        }
        System.out.println("  FINAL (ultimo en llegar)");
    }

    private static void imprimirBoleta(Venta venta) {
        System.out.println(LINEA);
        System.out.printf("                 BOLETA DE VENTA No %04d%n", venta.getNumero());
        System.out.println("  Cliente: " + venta.getCliente());
        System.out.println(LINEA);
        System.out.printf("  %4s  %-26s %10s %12s%n", "CANT", "PRODUCTO", "P. UNIT.", "SUBTOTAL");
        for (ItemPedido item : venta.getItems()) {
            System.out.printf("  %4d  %-26s %10.2f %12.2f%n",
                    item.getCantidad(), Producto.recortar(item.getProducto().getNombre(), 26),
                    item.getPrecioUnitario(), item.getSubtotal());
        }
        System.out.println(LINEA);
        System.out.printf("  %44s $ %10.2f%n", "TOTAL A PAGAR", venta.getTotal());
        System.out.println(LINEA);
    }

    // ------------------------------------------------------------------
    // 6. HISTORIAL (PILA)
    // ------------------------------------------------------------------

    private static void menuHistorial() {
        titulo("HISTORIAL DE VENTAS  -  ventas registradas: " + tienda.getCantidadVentas());
        System.out.println("  1. Ver ventas (la mas reciente primero)");
        System.out.println("  2. Anular la ultima venta (desapilar)");
        int opcion = Entrada.leerEntero("Opcion: ");

        if (opcion == 1) {
            Venta[] ventas = tienda.verHistorial();
            if (ventas.length == 0) {
                System.out.println("  Todavia no hay ventas.");
                return;
            }
            System.out.println("  CIMA (venta mas reciente)");
            for (Venta v : ventas) {
                System.out.printf("  Boleta %04d   %-20s %3d unid.   $ %8.2f%n",
                        v.getNumero(), v.getCliente(), v.getUnidades(), v.getTotal());
            }
            System.out.println("  FONDO (primera venta)");
            System.out.printf("  Total vendido: $ %.2f%n", tienda.totalVendido());
        } else if (opcion == 2) {
            Venta anulada = tienda.deshacerUltimaVenta();
            if (anulada == null) {
                System.out.println("  No hay ventas para anular.");
            } else {
                System.out.printf("  [OK] Se anulo la boleta %04d de %s por $ %.2f.%n",
                        anulada.getNumero(), anulada.getCliente(), anulada.getTotal());
                System.out.println("       Las " + anulada.getUnidades()
                        + " unidades volvieron al inventario.");
            }
        } else {
            System.out.println("  [!] Opcion no valida.");
        }
    }

    // ------------------------------------------------------------------
    // 7. REPORTES
    // ------------------------------------------------------------------

    private static void mostrarReportes() {
        titulo("REPORTES DEL NEGOCIO");
        System.out.printf("  Productos registrados ............ %d%n", tienda.getCantidadProductos());
        System.out.printf("  Valor del inventario (recursivo) . $ %.2f%n", tienda.valorInventario());
        System.out.printf("  Ventas realizadas ................ %d%n", tienda.getCantidadVentas());
        System.out.printf("  Total vendido .................... $ %.2f%n", tienda.totalVendido());
        System.out.printf("  Clientes esperando en caja ....... %d%n", tienda.getClientesEnCola());
        System.out.println();
        Producto[] bajos = tienda.productosConStockBajo();
        System.out.println("  Productos por reponer (stock menor a " + Tienda.STOCK_MINIMO + "):");
        if (bajos.length == 0) {
            System.out.println("  Ninguno. Todo el inventario tiene stock suficiente.");
        } else {
            imprimirTabla(bajos);
        }
    }

    // ------------------------------------------------------------------
    // UTILIDADES DE IMPRESIÓN
    // ------------------------------------------------------------------

    private static void imprimirTabla(Producto[] productos) {
        System.out.printf("%-7s %-24s %-11s %8s %6s%n", "CODIGO", "NOMBRE", "CATEGORIA", "PRECIO", "STOCK");
        System.out.println(LINEA);
        for (Producto p : productos) {
            System.out.println(p);
        }
        System.out.println(LINEA);
    }
}
