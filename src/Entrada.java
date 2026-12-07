import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Lectura de datos por teclado con validación.
 * Si el usuario escribe algo incorrecto, se le vuelve a pedir el dato
 * en lugar de que el programa se caiga.
 */
public class Entrada {

    private static final Scanner teclado = new Scanner(System.in);

    public static String leerLinea(String mensaje) {
        System.out.print(mensaje);
        try {
            // se quita el carácter BOM (﻿) que algunas terminales agregan al inicio
            return teclado.nextLine().replace("﻿", "").trim();
        } catch (NoSuchElementException e) {
            System.out.println();
            System.out.println("Fin de la entrada. Saliendo del sistema.");
            System.exit(0);
            return "";
        }
    }

    /** Lee un texto que no puede estar vacío. */
    public static String leerTexto(String mensaje) {
        while (true) {
            String texto = leerLinea(mensaje);
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("  [!] El dato no puede estar vacio.");
        }
    }

    /** Lee un número entero. */
    public static int leerEntero(String mensaje) {
        while (true) {
            String texto = leerLinea(mensaje);
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("  [!] Ingrese un numero entero valido.");
            }
        }
    }

    /** Lee un número entero mayor o igual que el mínimo indicado. */
    public static int leerEnteroMinimo(String mensaje, int minimo) {
        while (true) {
            int valor = leerEntero(mensaje);
            if (valor >= minimo) {
                return valor;
            }
            System.out.println("  [!] El valor debe ser mayor o igual a " + minimo + ".");
        }
    }

    /** Lee un número decimal mayor que cero (acepta punto o coma). */
    public static double leerDecimalPositivo(String mensaje) {
        while (true) {
            String texto = leerLinea(mensaje).replace(',', '.');
            try {
                double valor = Double.parseDouble(texto);
                if (valor > 0) {
                    return valor;
                }
                System.out.println("  [!] El valor debe ser mayor que 0.");
            } catch (NumberFormatException e) {
                System.out.println("  [!] Ingrese un numero valido (ejemplo: 4.50).");
            }
        }
    }
}
