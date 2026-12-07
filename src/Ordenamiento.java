/**
 * ALGORITMOS DE ORDENAMIENTO.
 *
 * Todos trabajan sobre una copia en arreglo del inventario, así la lista
 * enlazada conserva el orden en que se registraron los productos.
 * Cada método cuenta las comparaciones realizadas para analizar su eficiencia.
 */
public class Ordenamiento {

    private static long comparaciones;

    /** Comparaciones hechas por el último ordenamiento ejecutado. */
    public static long getComparaciones() {
        return comparaciones;
    }

    /**
     * MÉTODO BURBUJA (por precio, de menor a mayor).
     * Compara elementos vecinos y los intercambia si están en desorden; en cada
     * pasada el mayor "sube" al final. Si en una pasada no hubo intercambios,
     * el arreglo ya está ordenado y se termina antes.
     * Peor caso O(n^2), mejor caso O(n).
     */
    public static void burbujaPorPrecio(Producto[] a) {
        comparaciones = 0;
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            boolean huboIntercambio = false;
            for (int j = 0; j < n - 1 - i; j++) {
                comparaciones++;
                if (a[j].getPrecio() > a[j + 1].getPrecio()) {
                    intercambiar(a, j, j + 1);
                    huboIntercambio = true;
                }
            }
            if (!huboIntercambio) {
                break;
            }
        }
    }

    /**
     * MÉTODO DE INSERCIÓN (por stock, de menor a mayor).
     * Toma cada elemento y lo inserta en su lugar dentro de la parte ya
     * ordenada, desplazando a la derecha los mayores.
     * Peor caso O(n^2), mejor caso O(n).
     */
    public static void insercionPorStock(Producto[] a) {
        comparaciones = 0;
        for (int i = 1; i < a.length; i++) {
            Producto actual = a[i];
            int j = i - 1;
            while (j >= 0) {
                comparaciones++;
                if (a[j].getStock() > actual.getStock()) {
                    a[j + 1] = a[j];
                    j--;
                } else {
                    break;
                }
            }
            a[j + 1] = actual;
        }
    }

    /**
     * MÉTODO DE INSERCIÓN (por código). Se usa antes de la búsqueda binaria,
     * que necesita el arreglo ordenado.
     */
    public static void insercionPorCodigo(Producto[] a) {
        comparaciones = 0;
        for (int i = 1; i < a.length; i++) {
            Producto actual = a[i];
            int j = i - 1;
            while (j >= 0) {
                comparaciones++;
                if (a[j].getCodigo() > actual.getCodigo()) {
                    a[j + 1] = a[j];
                    j--;
                } else {
                    break;
                }
            }
            a[j + 1] = actual;
        }
    }

    /**
     * QUICKSORT (por nombre, orden alfabético). Algoritmo RECURSIVO.
     * Elige un pivote, deja a la izquierda los menores y a la derecha los
     * mayores, y se llama a sí mismo con cada mitad.
     * Caso promedio O(n log n), peor caso O(n^2).
     */
    public static void quickSortPorNombre(Producto[] a) {
        comparaciones = 0;
        quickSort(a, 0, a.length - 1);
    }

    private static void quickSort(Producto[] a, int izquierda, int derecha) {
        if (izquierda >= derecha) {
            return;                                    // caso base: 0 o 1 elemento
        }
        int posPivote = particion(a, izquierda, derecha);
        quickSort(a, izquierda, posPivote - 1);        // llamada recursiva izquierda
        quickSort(a, posPivote + 1, derecha);          // llamada recursiva derecha
    }

    private static int particion(Producto[] a, int izquierda, int derecha) {
        String pivote = a[derecha].getNombre();
        int i = izquierda - 1;
        for (int j = izquierda; j < derecha; j++) {
            comparaciones++;
            if (a[j].getNombre().compareToIgnoreCase(pivote) <= 0) {
                i++;
                intercambiar(a, i, j);
            }
        }
        intercambiar(a, i + 1, derecha);
        return i + 1;
    }

    private static void intercambiar(Producto[] a, int i, int j) {
        Producto temporal = a[i];
        a[i] = a[j];
        a[j] = temporal;
    }
}
