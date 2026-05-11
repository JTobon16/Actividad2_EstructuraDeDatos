/**
 * Clase Pila - Estructura LIFO (Last In First Out).
 * Guarda el historial de pedidos procesados.
 * El último pedido procesado será el primero en salir.
 *
 * @author Jonathan Tobon
 * Ingenieria de Software - Estructura de Datos
 */
public class Pila {

    private int cuenta;
    private Nodo cima;

    // Constructor
    public Pila() {
        cuenta = 0;
        cima = null;
    }

    // Verifica si la pila está vacía
    public boolean esVacia() {
        return cuenta == 0;
    }

    // Agrega un elemento a la cima
    public void apilar(Object dato) throws Exception {

        if (dato == null) {
            throw new Exception("El dato no puede ser nulo");
        }

        Nodo nuevo = new Nodo(dato);

        if (esVacia()) {
            cima = nuevo;
        } else {
            nuevo.setIzquierda(cima);
            cima.setDerecha(nuevo);
            cima = nuevo;
        }

        ++cuenta;
    }

    // Elimina el elemento de la cima
    public Object desapilar() throws Exception {

        if (esVacia()) {
            throw new Exception("La pila está vacía");
        }

        Object dato = cima.getDato();

        cima = cima.getIzquierda();

        if (cima != null) {
            cima.setDerecha(null);
        }

        --cuenta;

        return dato;
    }

    // Retorna el elemento en la cima
    public Object peek() throws Exception {

        if (esVacia()) {
            throw new Exception("La pila está vacía");
        }

        return cima.getDato();
    }

    // Retorna la cantidad de elementos
    public int tamanio() {
        return cuenta;
    }

    // Verifica si un dato existe en la pila
    public boolean contiene(Object dato) {

        Nodo actual = cima;

        while (actual != null) {

            if (actual.getDato().equals(dato)) {
                return true;
            }

            actual = actual.getIzquierda();
        }

        return false;
    }

    // Busca un dato dentro de la pila
    public int buscar(Object dato) {

        Nodo actual = cima;
        int posicion = 0;

        while (actual != null) {

            if (actual.getDato().equals(dato)) {
                return posicion;
            }

            actual = actual.getIzquierda();
            posicion++;
        }

        return -1;
    }

    // Limpia toda la pila
    public void limpiar() {
        cima = null;
        cuenta = 0;
    }

    // Muestra todos los elementos de la pila
    public void mostrar() throws Exception {

        if (esVacia()) {
            throw new Exception("La pila está vacía");
        }

        System.out.println("=== Historial de pedidos procesados ===");

        Nodo actual = cima;
        int i = cuenta;

        while (actual != null) {

            System.out.println("[" + i + "] " + actual.getDato());

            actual = actual.getIzquierda();
            i--;
        }
    }
}