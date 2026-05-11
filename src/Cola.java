/**
 * Clase Cola - Estructura FIFO (First In First Out).
 * Gestiona los pedidos pendientes por procesar.
 * El primer pedido en entrar será el primero en salir.
 *
 * @author Jonathan Tobon
 * Ingenieria de Software - Estructura de Datos
 */
public class Cola {

    private int cuenta;
    private Nodo frente;
    private Nodo fin;

    // Constructor
    public Cola() {
        cuenta = 0;
        frente = null;
        fin = null;
    }

    // Verifica si la cola está vacía
    public boolean esVacia() {
        return cuenta == 0;
    }

    // Agrega un elemento al final de la cola
    public void encolar(Object dato) throws Exception {

        if (dato == null) {
            throw new Exception("El dato no puede ser nulo");
        }

        Nodo nuevo = new Nodo(dato);

        if (esVacia()) {
            frente = nuevo;
            fin = nuevo;
        } else {
            fin.setDerecha(nuevo);
            nuevo.setIzquierda(fin);
            fin = nuevo;
        }

        ++cuenta;
    }

    // Elimina el elemento del frente
    public Object desencolar() throws Exception {

        if (esVacia()) {
            throw new Exception("La cola está vacía");
        }

        Object dato = frente.getDato();

        frente = frente.getDerecha();

        if (frente != null) {
            frente.setIzquierda(null);
        } else {
            fin = null;
        }

        --cuenta;

        return dato;
    }

    // Retorna el elemento del frente
    public Object peek() throws Exception {

        if (esVacia()) {
            throw new Exception("La cola está vacía");
        }

        return frente.getDato();
    }

    // Retorna la cantidad de elementos
    public int tamanio() {
        return cuenta;
    }

    // Verifica si existe un dato
    public boolean contiene(Object dato) {

        Nodo actual = frente;

        while (actual != null) {

            if (actual.getDato().equals(dato)) {
                return true;
            }

            actual = actual.getDerecha();
        }

        return false;
    }

    // Limpia la cola
    public void limpiar() {
        frente = null;
        fin = null;
        cuenta = 0;
    }

    // Muestra todos los elementos
    public void mostrar() throws Exception {

        if (esVacia()) {
            throw new Exception("La cola está vacía");
        }

        System.out.println("=== Pedidos pendientes ===");

        Nodo actual = frente;
        int i = 1;

        while (actual != null) {

            System.out.println("[" + i + "] " + actual.getDato());

            actual = actual.getDerecha();
            i++;
        }
    }
}