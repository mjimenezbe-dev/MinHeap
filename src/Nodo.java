/**
 * Nodo de un montículo mínimo.
 *
 * Cada nodo tiene una clave numérica, que define su prioridad dentro del montículo
 * (una clave menor significa mayor prioridad), y un dato de texto asociado.
 * Se permiten claves repetidas.
 */
public class Nodo {

    // Atributos
    private final int clave;
    private final String dato;

    // Constructor
    public Nodo(int clave, String dato) {
        this.clave = clave;
        this.dato = dato;
    }

    // Getters
    public int getClave() {
        return clave;
    }

    public String getDato() {
        return dato;
    }

    // Representación del nodo en la forma [clave] dato
    @Override
    public String toString() {
        return "[" + clave + "] " + dato;
    }
}
