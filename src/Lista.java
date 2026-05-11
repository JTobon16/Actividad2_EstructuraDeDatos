/**
 * Clase Lista - Lista doblemente enlazada personalizada.
 * Actúa como registro general de todos los pedidos del sistema.
 * Permite recorrer hacia adelante y hacia atrás usando nodos enlazados.
 * @author Jonathan Tobon
 * Ingenieria de Software - Estructura de Datos
 */
public class Lista {

    private int cuenta;
    private Nodo primero;
    private Nodo ultimo;

    public Lista() {
        cuenta = 0;
        primero = null;
        ultimo = null;
    }

    // Verifica si la lista está vacía
    public boolean esVacia() {
        return cuenta == 0;
    }

    // Agrega un elemento al final
    public void agregar(Object dato) throws Exception {
        if (dato == null) {
            throw new Exception("El dato no puede ser nulo");
        }
        Nodo objetivo = new Nodo(dato);
        if (esVacia()) {
            objetivo.setIzquierda(null);
            objetivo.setDerecha(null);
            primero = objetivo;
            ultimo = objetivo;
        } else {
            ultimo.setDerecha(objetivo);
            objetivo.setIzquierda(ultimo);
            objetivo.setDerecha(null);
            ultimo = objetivo;
        }
        ++cuenta;
    }

    // Agrega un elemento al inicio
    public void agregarAlInicio(Object dato) throws Exception {
        if (dato == null) {
            throw new Exception("El dato no puede ser nulo");
        }
        Nodo objetivo = new Nodo(dato);
        if (esVacia()) {
            objetivo.setIzquierda(null);
            objetivo.setDerecha(null);
            primero = objetivo;
            ultimo = objetivo;
        } else {
            objetivo.setDerecha(primero);
            objetivo.setIzquierda(null);
            primero.setIzquierda(objetivo);
            primero = objetivo;
        }
        ++cuenta;
    }

    // Agrega en una posición específica
    public void agregarEnPosicion(int indice, Object dato) throws Exception {
        if (dato == null) {
            throw new Exception("El dato no puede ser nulo");
        }
        if (indice < 0 || indice > cuenta) {
            throw new Exception("Posición fuera de rango: " + indice);
        }
        if (indice == 0) {
            agregarAlInicio(dato);
        } else if (indice == cuenta) {
            agregar(dato);
        } else {
            Nodo nuevo = new Nodo(dato);
            Nodo actual = buscar(indice);
            Nodo anterior = actual.getIzquierda();
            anterior.setDerecha(nuevo);
            nuevo.setIzquierda(anterior);
            nuevo.setDerecha(actual);
            actual.setIzquierda(nuevo);
            ++cuenta;
        }
    }

    // Elimina el primer elemento
    public void eliminarPrimero() throws Exception {
        if (esVacia()) {
            throw new Exception("La lista está vacía");
        }
        if (cuenta == 1) {
            primero = null;
            ultimo = null;
        } else {
            primero = primero.getDerecha();
            primero.setIzquierda(null);
        }
        --cuenta;
    }

    // Elimina el último elemento
    public void eliminarUltimo() throws Exception {
        if (esVacia()) {
            throw new Exception("La lista está vacía");
        }
        if (cuenta == 1) {
            primero = null;
            ultimo = null;
        } else {
            ultimo = ultimo.getIzquierda();
            ultimo.setDerecha(null);
        }
        --cuenta;
    }

    // Elimina en una posición específica
    public void eliminarEnPosicion(int indice) throws Exception {
        if (indice < 0 || indice >= cuenta) {
            throw new Exception("Posición fuera de rango: " + indice);
        }
        if (indice == 0) {
            eliminarPrimero();
        } else if (indice == cuenta - 1) {
            eliminarUltimo();
        } else {
            Nodo actual = buscar(indice);
            Nodo anterior = actual.getIzquierda();
            Nodo siguiente = actual.getDerecha();
            anterior.setDerecha(siguiente);
            siguiente.setIzquierda(anterior);
            --cuenta;
        }
    }

    // Metodo privado: busca nodo por índice
    private Nodo buscar(int indice) throws Exception {
        if (esVacia()) {
            throw new Exception("La lista está vacía");
        }
        if (indice < 0 || indice >= cuenta) {
            throw new Exception("Posición " + indice + " fuera del rango 0 - " + (cuenta - 1));
        }
        Nodo actual = primero;
        for (int i = 0; i < cuenta; i++) {
            if (indice == i) {
                break;
            }
            actual = actual.getDerecha();
        }
        return actual;
    }

    // Metodo privado: busca nodo por dato, retorna índice
    private int buscar(Object dato) throws Exception {
        if (esVacia()) {
            throw new Exception("La lista está vacía");
        }
        Nodo actual = primero;
        for (int i = 0; i < cuenta; i++) {
            if (actual.getDato().equals(dato)) {
                return i;
            }
            actual = actual.getDerecha();
        }
        throw new Exception("El elemento no está en la lista");
    }

    // Retorna el dato en una posición
    public Object buscarDato(int indice) throws Exception {
        Nodo objetivo = buscar(indice);
        return objetivo.getDato();
    }

    // Retorna el índice de un dato
    public int buscarDato(Object dato) throws Exception {
        return buscar(dato);
    }

    // Verifica si un dato existe en la lista
    public boolean contiene(Object dato) {
        Nodo actual = primero;
        while (actual != null) {
            if (actual.getDato().equals(dato)) {
                return true;
            }
            actual = actual.getDerecha();
        }
        return false;
    }

    // Retorna la cantidad de elementos
    public int cuentaElementos() {
        return cuenta;
    }

    // Limpia la lista completa
    public void limpiar() {
        primero = null;
        ultimo = null;
        cuenta = 0;
    }

    // Muestra los elementos de primero a último
    public void mostrarAdelante() throws Exception {
        if (esVacia()) {
            throw new Exception("La lista está vacía");
        }
        System.out.println("=== Lista de pedidos (primero → último) ===");
        Nodo actual = primero;
        int i = 1;
        while (actual != null) {
            System.out.println("[" + i + "] " + actual.getDato());
            actual = actual.getDerecha();
            i++;
        }
    }

    // Muestra los elementos de último a primero
    public void mostrarAtras() throws Exception {
        if (esVacia()) {
            throw new Exception("La lista está vacía");
        }
        System.out.println("=== Lista de pedidos (último → primero) ===");
        Nodo actual = ultimo;
        int i = cuenta;
        while (actual != null) {
            System.out.println("[" + i + "] " + actual.getDato());
            actual = actual.getIzquierda();
            i--;
        }
    }
}