import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Programa de consola para interactuar con un montículo mínimo.
 *
 * Cada nodo representa una tarea con una prioridad (clave): mientras menor sea la clave,
 * más urgente es la tarea, por lo que siempre aparece primero en la cima del montículo.
 */
public class Main {

    private static final Scanner ENTRADA = new Scanner(System.in);

    public static void main(String[] args) {
        MinHeap heap = new MinHeap();
        mostrarBienvenida();

        // Ciclo principal: se repite hasta que el usuario elija salir
        boolean continuar = true;
        while (continuar) {
            menu();
            int opcion = leerEntero("Seleccione una opción: ");
            System.out.println();
            switch (opcion) {
                case 1 -> insertar(heap);
                case 2 -> consultarCima(heap);
                case 3 -> eliminarMinimo(heap);
                case 4 -> construirDesdeArreglo(heap);
                case 5 -> mostrar(heap);
                case 6 -> cargarEjemplo(heap);
                case 0 -> continuar = false;
                default -> System.out.println("Opción no válida. Escriba un número del 0 al 6.");
            }
        }
        System.out.println("¡Hasta luego!");
        ENTRADA.close();
    }

    // ---------------------------------------------------------------------------------
    // Menú
    // ---------------------------------------------------------------------------------

    private static void mostrarBienvenida() {
        System.out.println("==============================================");
        System.out.println("      SIMULADOR DE MONTÍCULO MÍNIMO EN JAVA");
        System.out.println("==============================================");
        System.out.println("Cada nodo tiene una clave (prioridad) y un dato (texto).");
        System.out.println("La cima siempre contiene el nodo con la clave más pequeña.");
    }

    private static void menu() {
        System.out.println();
        System.out.println("----------------- MENÚ -----------------");
        System.out.println(" 1. Insertar un nodo");
        System.out.println(" 2. Consultar la cima (peek)");
        System.out.println(" 3. Eliminar la cima (eliminarMin)");
        System.out.println(" 4. Construir el montículo desde un arreglo (heapify)");
        System.out.println(" 5. Mostrar el montículo");
        System.out.println(" 6. Cargar datos de ejemplo");
        System.out.println(" 0. Salir");
        System.out.println("----------------------------------------");
    }

    // ---------------------------------------------------------------------------------
    // Opciones del menú
    // ---------------------------------------------------------------------------------

    private static void insertar(MinHeap heap) {
        int clave = leerEntero("Clave (prioridad) del nodo: ");
        String dato = leerTexto("Dato asociado: ");
        heap.insertar(clave, dato);
        System.out.println("Nodo [" + clave + "] " + dato + " insertado correctamente.");
        heap.imprimirArbol();
    }

    private static void consultarCima(MinHeap heap) {
        Nodo cima = heap.peek();
        if (cima == null) {
            avisarVacio();
        } else {
            System.out.println("La cima del montículo es: " + cima);
        }
    }

    private static void eliminarMinimo(MinHeap heap) {
        Nodo eliminado = heap.eliminarMin();
        if (eliminado == null) {
            avisarVacio();
            return;
        }
        System.out.println("Se eliminó la cima: " + eliminado);
        System.out.println("Montículo después de reacomodar los nodos:");
        heap.imprimirArbol();
    }

    // Lee una lista de nodos escrita por el usuario y la convierte en un montículo
    private static void construirDesdeArreglo(MinHeap heap) {
        System.out.println("Escriba los nodos separados por comas. Cada nodo puede ser solo una clave");
        System.out.println("o una clave seguida de dos puntos y su dato. Ejemplo: 9:Llamar, 4, 7:Estudiar, 1");
        if (!heap.estaVacio()) {
            System.out.println("Atención: el contenido actual del montículo será reemplazado.");
        }

        List<Nodo> arreglo = null;
        while (arreglo == null) {
            arreglo = convertirEnNodos(leerTexto("Nodos: "));
        }

        System.out.println("Arreglo recibido (desordenado):");
        for (int i = 0; i < arreglo.size(); i++) {
            System.out.println("  " + i + ": " + arreglo.get(i));
        }

        heap.heapify(arreglo);
        System.out.println("Montículo resultante después de heapify:");
        heap.imprimirArreglo();
        System.out.println("Vista como árbol:");
        heap.imprimirArbol();
    }

    private static void mostrar(MinHeap heap) {
        if (heap.estaVacio()) {
            avisarVacio();
            return;
        }
        System.out.println("Montículo con " + heap.tamano() + " nodo(s).");
        System.out.println("Arreglo (índice: nodo):");
        heap.imprimirArreglo();
        System.out.println("Vista como árbol:");
        heap.imprimirArbol();
    }

    // Inserta un conjunto de tareas de ejemplo para probar el programa rápidamente
    private static void cargarEjemplo(MinHeap heap) {
        int[] claves = {5, 3, 8, 1, 9, 2, 7, 3};
        String[] datos = {"Revisar correos", "Preparar informe", "Ordenar archivos", "Atender cliente",
                "Actualizar documentación", "Corregir error en producción", "Reunión de equipo", "Llamar a proveedor"};
        for (int i = 0; i < claves.length; i++) {
            heap.insertar(claves[i], datos[i]);
        }
        System.out.println("Se insertaron " + claves.length + " tareas de ejemplo.");
        heap.imprimirArbol();
    }

    private static void avisarVacio() {
        System.out.println("El montículo está vacío. Inserte nodos o cargue los datos de ejemplo (opción 6).");
    }

    // ---------------------------------------------------------------------------------
    // Lectura de datos con validación
    // ---------------------------------------------------------------------------------

    // Convierte un texto como "9:Llamar, 4, 7:Estudiar" en una lista de nodos.
    // Devuelve null (y explica el error) si algún elemento no es válido.
    private static List<Nodo> convertirEnNodos(String texto) {
        List<Nodo> nodos = new ArrayList<>();
        for (String elemento : texto.split(",")) {
            elemento = elemento.trim();
            if (elemento.isEmpty()) {
                continue;
            }
            String[] partes = elemento.split(":", 2);
            try {
                int clave = Integer.parseInt(partes[0].trim());
                String dato = partes.length > 1 && !partes[1].isBlank()
                        ? partes[1].trim()
                        : "Elemento " + (nodos.size() + 1);
                nodos.add(new Nodo(clave, dato));
            } catch (NumberFormatException e) {
                System.out.println("'" + elemento + "' no es válido: la clave debe ser un número entero.");
                return null;
            }
        }
        if (nodos.isEmpty()) {
            System.out.println("Debe escribir al menos un nodo.");
            return null;
        }
        return nodos;
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerLinea(mensaje));
            } catch (NumberFormatException e) {
                System.out.println("Debe escribir un número entero.");
            }
        }
    }

    private static String leerTexto(String mensaje) {
        while (true) {
            String texto = leerLinea(mensaje);
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("El valor no puede quedar vacío.");
        }
    }

    // Lee una línea completa; si la entrada se termina, el programa cierra de forma ordenada
    private static String leerLinea(String mensaje) {
        System.out.print(mensaje);
        if (!ENTRADA.hasNextLine()) {
            System.out.println();
            System.out.println("Fin de la entrada. ¡Hasta luego!");
            System.exit(0);
        }
        return ENTRADA.nextLine().trim();
    }
}
