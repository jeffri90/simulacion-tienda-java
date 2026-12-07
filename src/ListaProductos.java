/**
 * ESTRUCTURA: LISTA ENLAZADA SIMPLE.
 *
 * Guarda el inventario del minimarket. Cada nodo tiene un producto y una
 * referencia al siguiente nodo. Se usa una lista enlazada porque la cantidad
 * de productos cambia constantemente (se agregan y se eliminan) y la lista
 * crece o se reduce sin tener que redimensionar un arreglo.
 */
public class ListaProductos {

    /** Nodo de la lista: un producto y el enlace al siguiente nodo. */
    private static class Nodo {
        Producto dato;
        Nodo siguiente;

        Nodo(Producto dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }

    private Nodo cabeza;   // primer nodo de la lista
    private Nodo ultimo;   // último nodo (permite insertar al final en O(1))
    private int tamano;

    /**
     * Inserta un producto al final de la lista.
     * Devuelve false si ya existe un producto con el mismo código.
     */
    public boolean agregar(Producto producto) {
        if (buscarPorCodigo(producto.getCodigo()) != null) {
            return false;
        }
        Nodo nuevo = new Nodo(producto);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            ultimo.siguiente = nuevo;
        }
        ultimo = nuevo;
        tamano++;
        return true;
    }

    /** Búsqueda secuencial por código: recorre nodo por nodo. O(n). */
    public Producto buscarPorCodigo(int codigo) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.dato.getCodigo() == codigo) {
                return actual.dato;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    /**
     * ALGORITMO: BÚSQUEDA SECUENCIAL por nombre.
     * Recorre toda la lista y devuelve los productos cuyo nombre contiene el
     * texto buscado (sin importar mayúsculas o minúsculas). O(n).
     */
    public Producto[] buscarPorNombre(String texto) {
        String buscado = texto.toLowerCase();
        Producto[] temporal = new Producto[tamano];
        int encontrados = 0;

        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.dato.getNombre().toLowerCase().contains(buscado)) {
                temporal[encontrados] = actual.dato;
                encontrados++;
            }
            actual = actual.siguiente;
        }

        Producto[] resultado = new Producto[encontrados];
        System.arraycopy(temporal, 0, resultado, 0, encontrados);
        return resultado;
    }

    /**
     * Elimina el nodo que contiene el código indicado y reconecta la lista.
     * Devuelve el producto eliminado o null si no existe.
     */
    public Producto eliminar(int codigo) {
        Nodo anterior = null;
        Nodo actual = cabeza;

        while (actual != null && actual.dato.getCodigo() != codigo) {
            anterior = actual;
            actual = actual.siguiente;
        }
        if (actual == null) {
            return null;                       // no se encontró
        }
        if (anterior == null) {
            cabeza = actual.siguiente;         // se eliminó el primero
        } else {
            anterior.siguiente = actual.siguiente;
        }
        if (actual == ultimo) {
            ultimo = anterior;                 // se eliminó el último
        }
        tamano--;
        return actual.dato;
    }

    /** Copia los productos a un arreglo para poder ordenarlos sin alterar la lista. */
    public Producto[] aArreglo() {
        Producto[] arreglo = new Producto[tamano];
        Nodo actual = cabeza;
        int i = 0;
        while (actual != null) {
            arreglo[i++] = actual.dato;
            actual = actual.siguiente;
        }
        return arreglo;
    }

    /** Valor total del inventario (precio x stock de todos los productos). */
    public double valorInventario() {
        return valorInventarioRecursivo(cabeza);
    }

    /**
     * RECURSIVIDAD: el valor de la lista es el valor del nodo actual
     * más el valor del resto de la lista.
     * Caso base: nodo nulo (fin de la lista) vale 0.
     */
    private double valorInventarioRecursivo(Nodo nodo) {
        if (nodo == null) {
            return 0;
        }
        return nodo.dato.getPrecio() * nodo.dato.getStock()
                + valorInventarioRecursivo(nodo.siguiente);
    }

    public int getTamano() {
        return tamano;
    }

    public boolean estaVacia() {
        return tamano == 0;
    }
}
