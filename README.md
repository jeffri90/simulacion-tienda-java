# Simulación Algorítmica de Procesos Empresariales en Java

**Sistema de gestión de ventas del "Minimarket El Ahorro"**: un programa de consola en Java que simula el inventario, la atención en caja, las ventas y la anulación de ventas de una tienda, usando estructuras de datos y algoritmos implementados desde cero.

## Estructuras y algoritmos utilizados

| Proceso del negocio | Estructura / algoritmo | Clase |
|---|---|---|
| Inventario de productos | Lista enlazada simple | `ListaProductos` |
| Clientes esperando en caja | Cola (FIFO) | `ColaClientes` |
| Historial de ventas y anulación | Pila (LIFO) | `PilaVentas` |
| Listar por precio | Ordenamiento burbuja | `Ordenamiento` |
| Listar por stock / por código | Ordenamiento por inserción | `Ordenamiento` |
| Listar por nombre | Quicksort (recursivo) | `Ordenamiento` |
| Buscar por código | Búsqueda binaria (recursiva) | `Busqueda` |
| Buscar por nombre | Búsqueda secuencial | `ListaProductos` |
| Valor del inventario | Recursividad sobre la lista | `ListaProductos` |

## Menú principal

```
1. Agregar producto
2. Buscar producto
3. Mostrar productos
4. Eliminar producto
5. Atencion en caja (cola de clientes)
6. Historial de ventas (pila)
7. Reportes
0. Salir
```

## Cómo ejecutarlo

Requisito: Java (JDK 8 o superior).

```bash
javac -d out src/*.java
java -cp out Main
```

También se puede abrir la carpeta `src` en NetBeans, IntelliJ o VS Code y ejecutar la clase `Main`.

## Contenido del repositorio

```
src/        Código fuente (12 archivos .java)
docs/       Informe técnico en Word y diagramas de flujo
capturas/   Capturas de ejecución del programa
```

## Ejemplo de ejecución

![Menú principal](capturas/01_menu_y_listado.png)

![Boleta de venta](capturas/11_atender_cliente_boleta.png)
