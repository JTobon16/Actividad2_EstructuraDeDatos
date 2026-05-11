/**
 * Clase Nodo - Unidad básica de las estructuras de datos enlazadas.
 * Guarda un dato genérico y referencias al nodo anterior y siguiente.
 * @author Jonathan Tobon
 * Ingenieria de Software - Estructura de Datos
 */
public class Nodo {

    private Object dato;
    private Nodo izquierda;  // nodo anterior
    private Nodo derecha;    // nodo siguiente

    // Constructor
    public Nodo() {
    }

    // Constructor con dato
    public Nodo(Object dato) {
        this.dato = dato;
    }

    // Getters y Setters
    public Object getDato() {
        return dato;
    }

    public void setDato(Object dato) {
        this.dato = dato;
    }

    public Nodo getIzquierda() {
        return izquierda;
    }

    public void setIzquierda(Nodo vecino) {
        this.izquierda = vecino;
    }

    public Nodo getDerecha() {
        return derecha;
    }

    public void setDerecha(Nodo vecino) {
        this.derecha = vecino;
    }
}