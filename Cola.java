/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructura.colas;

/**
 *
 * @author viole
 * Implementación de una cola lineal dinámica con comportamiento FIFO
 * (Primero en entrar, primero en salir).
 * @param <T> Tipo de elementos de la cola.
 */
public class Cola<T> {

    private Nodo<T> frente;
    private Nodo<T> finalCola;
    private int tamano;

    /**
     * Crea una cola vacía.
     */
    public Cola() {
        this.frente = null;
        this.finalCola = null;
        this.tamano = 0;
    }

    /**
     * Agrega un elemento al final de la cola (enqueue / encolar).
     *
     * @param valor Elemento a insertar.
     */
    public void enqueue(T valor) {
        Nodo<T> nuevoNodo = new Nodo<>(valor);

        if (isEmpty()) {
            // Si estaba vacía, el nuevo nodo es el primero y el último a la vez
            frente = nuevoNodo;
            finalCola = nuevoNodo;
        } else {
            // Se conecta después del último actual y pasa a ser el nuevo final
            finalCola.setSiguiente(nuevoNodo);
            finalCola = nuevoNodo;
        }
        tamano++;
    }

    /**
     * Retira y devuelve el elemento que está al frente de la cola (dequeue / desencolar).
     *
     * @return Elemento que estaba al frente.
     * @throws IllegalStateException Si la cola está vacía.
     */
    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Error: la cola esta vacia, no se puede desencolar.");
        }

        T datoSalida = frente.getDato();
        frente = frente.getSiguiente();

        // Si ya no hay nadie al frente, la cola quedó vacía: limpiamos finalCola
        if (frente == null) {
            finalCola = null;
        }
        tamano--;

        return datoSalida;
    }

    /**
     * Consulta el elemento al frente sin eliminarlo (peek).
     *
     * @return Elemento actualmente al frente.
     * @throws IllegalStateException Si la cola está vacía.
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Error: la cola esta vacia, no hay elemento al frente.");
        }
        return frente.getDato();
    }

    /**
     * Indica si la cola no tiene elementos.
     *
     * @return {@code true} si está vacía, {@code false} si tiene al menos uno.
     */
    public boolean isEmpty() {
        return frente == null;
    }

    /**
     * Devuelve cuántos elementos hay actualmente en la cola.
     *
     * @return Cantidad de elementos.
     */
    public int size() {
        return tamano;
    }

    /**
     * Obtiene el nodo al frente de la cola.
     *
     * @return Nodo frente.
     */
    public Nodo<T> getFrente() {
        return frente;
    }

    /**
     * Obtiene el nodo al final de la cola.
     *
     * @return Nodo final.
     */
    public Nodo<T> getFinalCola() {
        return finalCola;
    }
}
