# Montículo mínimo (min-heap) en Java

Tercera práctica de implementación de estructuras de datos — Estructuras de Datos (SOFT-10), Universidad CENFOTEC, C3-2026.

Autor: Manuel Jiménez Benavides

## Descripción

El programa implementa un montículo mínimo sobre un `ArrayList`. La cima (índice 0) siempre contiene el nodo con la clave más pequeña, y la clave de cada nodo es menor o igual que la de sus hijos. Se permiten claves repetidas. El usuario trabaja con la estructura desde un menú de consola, en el que cada nodo representa una tarea con su prioridad.

Para un nodo en el índice *i*: su hijo izquierdo está en *2i + 1*, su hijo derecho en *2i + 2* y su padre en *(i - 1) / 2*.

## Estructura del proyecto

```
src/
├── Main.java      Menú de consola y lectura validada de datos
├── MinHeap.java   Montículo mínimo (atributo: monticulo)
└── Nodo.java      Nodo del montículo (clave y dato)
Monticulos_y_Dijkstra.txt   Explicación de la aplicación de los montículos al algoritmo de Dijkstra
```

### Clase `MinHeap`

| Método | Descripción |
|--------|-------------|
| `insertar(clave, dato)` | Crea un nodo, lo agrega al final del arreglo y aplica `upHeapify()`. |
| `eliminarMin()` | Retorna la cima. Antes, coloca el último nodo en la cima y aplica `downHeapify()`. |
| `peek()` | Retorna la cima sin eliminarla. |
| `heapify(arreglo)` | Convierte un arreglo desordenado en un montículo válido y reemplaza con él el contenido anterior del atributo `monticulo`. |
| `upHeapify(i)` | (Privado, recursivo) Intercambia el nodo con su padre mientras su clave sea menor. |
| `downHeapify(i)` | (Privado, recursivo) Intercambia el nodo con su hijo más pequeño mientras alguno de sus hijos tenga una clave menor. |
| `imprimirArreglo()` / `imprimirArbol()` | Muestran el montículo como arreglo y con forma de árbol. |
| `esValido()` | Revisa que se cumpla la propiedad de ordenamiento (útil para pruebas). |

## Pasos realizados

1. **Clase `Nodo`.** Guarda una clave numérica (la prioridad) y un dato de texto.
2. **Inserción.** El nodo nuevo se coloca al final del arreglo y `upHeapify()` lo compara con su padre. Si su clave es menor, se intercambian y el método se llama de nuevo desde la nueva posición, hasta que el nodo llega a la cima o su padre tiene una clave menor o igual.
3. **Eliminación de la cima.** Se guarda la cima, el último nodo se mueve a la posición 0 y `downHeapify()` lo compara con sus hijos. Si alguno es menor, se intercambia con el más pequeño de los dos y el método se llama de nuevo, hasta que el nodo queda en su lugar.
4. **Heapify.** Se copia el arreglo recibido en el atributo `monticulo` y se aplica `downHeapify()` desde el último nodo que tiene hijos, índice *(n - 2) / 2*, hasta la cima. Las hojas no se revisan porque por sí solas ya cumplen la propiedad. Este método es más eficiente, O(n), que insertar los nodos uno por uno, O(n log n).
5. **Menú de consola.** Permite insertar, consultar la cima, eliminar la cima, construir el montículo desde una lista escrita por el usuario (por ejemplo `9:Llamar, 4, 7:Estudiar, 1`), mostrar el montículo y cargar datos de ejemplo. Todas las entradas se validan, de modo que un valor incorrecto no detiene el programa.
6. **Pruebas.** Se ejecutaron miles de inserciones, eliminaciones y llamadas a `heapify()` con datos aleatorios, comparando los resultados con la clase `PriorityQueue` de Java y verificando con `esValido()` que el montículo cumpliera la propiedad después de cada operación.
7. **Dijkstra.** El archivo `Monticulos_y_Dijkstra.txt` explica cómo el algoritmo de Dijkstra usa un montículo mínimo como cola de prioridad para escoger, en cada paso, el nodo más cercano.

## Ejecución

Requiere **Java 21** o superior.

En IntelliJ IDEA: abrir la carpeta del proyecto y ejecutar `Main`.

Desde la terminal:

```bash
javac -d out src/*.java
java -cp out Main
```

### Ejemplo

Datos de ejemplo (opción 6):

```
+- [1] Atender cliente
   +- [3] Preparar informe
   |  +- [3] Llamar a proveedor
   |  |  +- [5] Revisar correos
   |  +- [9] Actualizar documentación
   +- [2] Corregir error en producción
      +- [8] Ordenar archivos
      +- [7] Reunión de equipo
```

Después de `eliminarMin()`, que retorna `[1] Atender cliente`:

```
+- [2] Corregir error en producción
   +- [3] Preparar informe
   |  +- [3] Llamar a proveedor
   |  +- [9] Actualizar documentación
   +- [5] Revisar correos
      +- [8] Ordenar archivos
      +- [7] Reunión de equipo
```
