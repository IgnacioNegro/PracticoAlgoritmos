package colas;

import modelos.Nodo;

public class Cola {
    private Nodo primero;
    private Nodo ultimo;
    
    
    public Cola() {
        this.primero = null;
        this.ultimo = null;
        
    }
    
    
    public void enqueue(int elemento) {
        Nodo nuevoNodo = new Nodo(elemento);
        if (isEmpty()) {
            primero = nuevoNodo;
            ultimo= nuevoNodo;
        } else {
            ultimo.siguiente = nuevoNodo;
            ultimo = nuevoNodo;
        }
        
    }
    
    
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Error: Cola vacía");
            return -1;
        }
        int valor = primero.dato;
        primero = primero.siguiente;
        if (primero == null) {
            ultimo = null;
        }        
        return valor;
    }
    
   
    public int peek() {
        if (isEmpty()) {
            System.out.println("Error: Cola vacía");
            return -1;
        }
        return primero.dato;
    }
    
   
    public boolean isEmpty() {
        return primero == null;
    }
    
    
    public void mostrar() {
        if (isEmpty()) {
            System.out.println("Cola vacía");
            return;
        }
        System.out.print("Cola [frente -> final]: ");
        Nodo actual = primero;
        while (actual != null) {
            System.out.print(actual.dato + " -> ");
            actual = actual.siguiente;
        }
        System.out.println();
    }
}
