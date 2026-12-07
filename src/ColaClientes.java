/**
 * ESTRUCTURA: COLA (FIFO - First In, First Out).
 *
 * Simula la fila de clientes frente a la caja: el primero que llega es el
 * primero en ser atendido. Implementada con nodos enlazados; encolar y
 * desencolar son O(1) porque se guardan referencias al frente y al final.
 */
public class ColaClientes {

    private static class Nodo {
        Cliente dato;
        Nodo siguiente;

        Nodo(Cliente dato) {
            this.dato = dato;
        }
    }

    private Nodo frente;   // el próximo en ser atendido
    private Nodo fin;      // el último que llegó
    private int tamano;

    /** Un cliente llega y se forma al final de la fila. */
    public void encolar(Cliente cliente) {
        Nodo nuevo = new Nodo(cliente);
        if (estaVacia()) {
            frente = nuevo;
        } else {
            fin.siguiente = nuevo;
        }
        fin = nuevo;
        tamano++;
    }

    /** Sale de la fila el cliente del frente (el que llegó primero). */
    public Cliente desencolar() {
        if (estaVacia()) {
            return null;
        }
        Cliente atendido = frente.dato;
        frente = frente.siguiente;
        if (frente == null) {
            fin = null;
        }
        tamano--;
        return atendido;
    }

    /** Muestra quién sigue sin sacarlo de la fila. */
    public Cliente verFrente() {
        return estaVacia() ? null : frente.dato;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int getTamano() {
        return tamano;
    }

    /** Copia la cola en orden (del frente al final) para mostrarla. */
    public Cliente[] aArreglo() {
        Cliente[] arreglo = new Cliente[tamano];
        Nodo actual = frente;
        int i = 0;
        while (actual != null) {
            arreglo[i++] = actual.dato;
            actual = actual.siguiente;
        }
        return arreglo;
    }
}
