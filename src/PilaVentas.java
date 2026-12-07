/**
 * ESTRUCTURA: PILA (LIFO - Last In, First Out).
 *
 * Guarda el historial de ventas. La última venta realizada queda en la cima,
 * así se puede consultar o ANULAR (deshacer) la venta más reciente en O(1),
 * igual que el botón "deshacer" de un programa.
 */
public class PilaVentas {

    private static class Nodo {
        Venta dato;
        Nodo debajo;

        Nodo(Venta dato, Nodo debajo) {
            this.dato = dato;
            this.debajo = debajo;
        }
    }

    private Nodo cima;
    private int tamano;

    /** Coloca una venta encima de la pila. */
    public void apilar(Venta venta) {
        cima = new Nodo(venta, cima);
        tamano++;
    }

    /** Quita y devuelve la venta de la cima (la más reciente). */
    public Venta desapilar() {
        if (estaVacia()) {
            return null;
        }
        Venta venta = cima.dato;
        cima = cima.debajo;
        tamano--;
        return venta;
    }

    public Venta verCima() {
        return estaVacia() ? null : cima.dato;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public int getTamano() {
        return tamano;
    }

    /** Copia la pila desde la cima hacia abajo (de la más reciente a la más antigua). */
    public Venta[] aArreglo() {
        Venta[] arreglo = new Venta[tamano];
        Nodo actual = cima;
        int i = 0;
        while (actual != null) {
            arreglo[i++] = actual.dato;
            actual = actual.debajo;
        }
        return arreglo;
    }

    /** Suma el total de todas las ventas guardadas. */
    public double totalVendido() {
        double total = 0;
        Nodo actual = cima;
        while (actual != null) {
            total += actual.dato.getTotal();
            actual = actual.debajo;
        }
        return total;
    }
}
