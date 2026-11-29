import java.util.ArrayList;
import java.util.List;

/**
 * Montículo mínimo (min-heap) implementado sobre un ArrayList.
 *
 * Propiedad de ordenamiento: la clave de cada nodo es menor o igual que la de sus hijos,
 * por lo que la cima (índice 0) siempre contiene el nodo con la clave más pequeña.
 *
 * Para un nodo en el índice i:
 *  - hijo izquierdo:  2i + 1
 *  - hijo derecho:    2i + 2
 *  - padre:           (i - 1) / 2
 */
public class MinHeap {

    // Atributos
    private ArrayList<Nodo> monticulo;

    // Constructor: el montículo inicia vacío
    public MinHeap() {
        this.monticulo = new ArrayList<>();
    }

    // ---------------------------------------------------------------------------------
    // Consultas básicas
    // ---------------------------------------------------------------------------------

    public boolean estaVacio() {
        return monticulo.isEmpty();
    }

    public int tamano() {
        return monticulo.size();
    }

    // Devuelve la cima sin eliminarla, o null si el montículo está vacío
    public Nodo peek() {
        return estaVacio() ? null : monticulo.getFirst();
    }

    // ---------------------------------------------------------------------------------
    // Cálculo de posiciones
    // ---------------------------------------------------------------------------------

    private int padre(int i) {
        return (i - 1) / 2;
    }

    private int hijoIzquierdo(int i) {
        return 2 * i + 1;
    }

    private int hijoDerecho(int i) {
        return 2 * i + 2;
    }

    // Intercambia dos nodos del arreglo
    private void intercambiar(int i, int j) {
        Nodo temporal = monticulo.get(i);
        monticulo.set(i, monticulo.get(j));
        monticulo.set(j, temporal);
    }

    // ---------------------------------------------------------------------------------
    // Inserción
    // ---------------------------------------------------------------------------------

    // Crea un nodo con los datos recibidos, lo coloca al final del arreglo
    // y lo hace subir hasta la posición que le corresponde
    public void insertar(int clave, String dato) {
        monticulo.add(new Nodo(clave, dato));
        upHeapify(monticulo.size() - 1);
    }

    // Sube el nodo del índice i mientras su clave sea menor que la de su padre.
    // Es recursivo: después de cada intercambio se vuelve a evaluar el nodo en su nueva posición.
    private void upHeapify(int i) {
        if (i == 0) {
            return; // La cima no tiene padre
        }
        int p = padre(i);
        if (monticulo.get(i).getClave() < monticulo.get(p).getClave()) {
            intercambiar(i, p);
            upHeapify(p);
        }
    }

    // ---------------------------------------------------------------------------------
    // Eliminación de la cima
    // ---------------------------------------------------------------------------------

    // Retorna la cima del montículo. Antes, coloca el último nodo en la cima
    // y lo hace bajar hasta restaurar la propiedad de ordenamiento.
    // Devuelve null si el montículo está vacío.
    public Nodo eliminarMin() {
        if (estaVacio()) {
            return null;
        }
        Nodo minimo = monticulo.getFirst();
        Nodo ultimo = monticulo.removeLast();
        if (!estaVacio()) {
            monticulo.set(0, ultimo);
            downHeapify(0);
        }
        return minimo;
    }

    // Baja el nodo del índice i intercambiándolo con su hijo más pequeño
    // mientras alguno de sus hijos tenga una clave menor.
    // Es recursivo: después de cada intercambio se vuelve a evaluar el nodo en su nueva posición.
    private void downHeapify(int i) {
        int izquierdo = hijoIzquierdo(i);
        int derecho = hijoDerecho(i);
        int menor = i;

        if (izquierdo < monticulo.size() && monticulo.get(izquierdo).getClave() < monticulo.get(menor).getClave()) {
            menor = izquierdo;
        }
        if (derecho < monticulo.size() && monticulo.get(derecho).getClave() < monticulo.get(menor).getClave()) {
            menor = derecho;
        }
        if (menor != i) {
            intercambiar(i, menor);
            downHeapify(menor);
        }
    }

    // ---------------------------------------------------------------------------------
    // Construcción a partir de un arreglo
    // ---------------------------------------------------------------------------------

    // Convierte un arreglo posiblemente desordenado en un montículo válido
    // y reemplaza con él el contenido anterior del montículo.
    // Se aplica downHeapify desde el último nodo que tiene hijos hasta la cima;
    // las hojas no se revisan porque, por sí solas, ya cumplen la propiedad.
    public void heapify(List<Nodo> arreglo) {
        this.monticulo = new ArrayList<>(arreglo);
        for (int i = padre(monticulo.size() - 1); i >= 0; i--) {
            downHeapify(i);
        }
    }

    // ---------------------------------------------------------------------------------
    // Impresión
    // ---------------------------------------------------------------------------------

    // Muestra el arreglo tal como está guardado, con el índice de cada nodo
    public void imprimirArreglo() {
        if (estaVacio()) {
            System.out.println("(El montículo está vacío)");
            return;
        }
        for (int i = 0; i < monticulo.size(); i++) {
            System.out.println("  " + i + ": " + monticulo.get(i));
        }
    }

    // Muestra el montículo con forma de árbol, empezando por la cima
    public void imprimirArbol() {
        if (estaVacio()) {
            System.out.println("(El montículo está vacío)");
            return;
        }
        imprimirNodo(0, "", true);
    }

    // Impresión recursiva de un nodo y sus hijos (primero el izquierdo, luego el derecho)
    private void imprimirNodo(int i, String indentacion, boolean esUltimo) {
        System.out.println(indentacion + "+- " + monticulo.get(i));
        indentacion += esUltimo ? "   " : "|  ";
        int izquierdo = hijoIzquierdo(i);
        int derecho = hijoDerecho(i);
        if (izquierdo < monticulo.size()) {
            imprimirNodo(izquierdo, indentacion, derecho >= monticulo.size());
        }
        if (derecho < monticulo.size()) {
            imprimirNodo(derecho, indentacion, true);
        }
    }

    // ---------------------------------------------------------------------------------
    // Verificación
    // ---------------------------------------------------------------------------------

    // Revisa que todos los nodos cumplan la propiedad de ordenamiento (útil para pruebas)
    public boolean esValido() {
        for (int i = 1; i < monticulo.size(); i++) {
            if (monticulo.get(i).getClave() < monticulo.get(padre(i)).getClave()) {
                return false;
            }
        }
        return true;
    }
}
