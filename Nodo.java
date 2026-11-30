/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estructura.colas;

/**
 *
 * @author viole
 * Representa un nodo individual de la cola.
 * Guarda un dato y la referencia al siguiente nodo detrás de él.
 *
 * @param <T> Tipo de dato almacenado en el nodo.
 */
public class Nodo<T> {

    private T dato;
    private Nodo<T> siguiente;

    /**
     * Crea un nodo con un dato inicial y sin siguiente nodo.
     *
     * @param dato Valor que almacenará el nodo.
     */
    public Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    /**
     * Obtiene el dato guardado en el nodo.
     *
     * @return Dato del nodo.
     */
    public T getDato() {
        return dato;
    }

    /**
     * Modifica el dato guardado en el nodo.
     *
     * @param dato Nuevo valor del nodo.
     */
    public void setDato(T dato) {
        this.dato = dato;
    }

    /**
     * Obtiene el nodo que está detrás de este.
     *
     * @return Siguiente nodo o {@code null} si es el último.
     */
    public Nodo<T> getSiguiente() {
        return siguiente;
    }

    /**
     * Enlaza este nodo con el que irá detrás de él.
     *
     * @param siguiente Nodo siguiente en la cola.
     */
    public void setSiguiente(Nodo<T> siguiente) {
        this.siguiente = siguiente;
    }
}