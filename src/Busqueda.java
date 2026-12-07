/**
 * ALGORITMO DE BÚSQUEDA BINARIA (versión recursiva).
 *
 * Funciona sobre un arreglo ORDENADO por código. En cada paso compara con el
 * elemento del medio y descarta la mitad donde no puede estar el código.
 * Complejidad O(log n): con 1000 productos bastan unas 10 comparaciones.
 */
public class Busqueda {

    private static int pasos;

    /** Comparaciones realizadas en la última búsqueda. */
    public static int getPasos() {
        return pasos;
    }

    /** Devuelve la posición del producto con ese código, o -1 si no está. */
    public static int binariaPorCodigo(Producto[] ordenados, int codigo) {
        pasos = 0;
        return binariaRecursiva(ordenados, codigo, 0, ordenados.length - 1);
    }

    private static int binariaRecursiva(Producto[] a, int codigo, int inicio, int fin) {
        if (inicio > fin) {
            return -1;                                   // caso base: no encontrado
        }
        pasos++;
        int medio = (inicio + fin) / 2;
        int codigoMedio = a[medio].getCodigo();

        if (codigoMedio == codigo) {
            return medio;                                // caso base: encontrado
        } else if (codigo < codigoMedio) {
            return binariaRecursiva(a, codigo, inicio, medio - 1);   // mitad izquierda
        } else {
            return binariaRecursiva(a, codigo, medio + 1, fin);      // mitad derecha
        }
    }
}
