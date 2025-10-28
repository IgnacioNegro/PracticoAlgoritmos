package pilas;

import modelos.Nodo;

public class Pila {
    Nodo tope;

    public Pila(){
        tope = null;
    };

    public Pila(int valor){
        Nodo nuevo = new Nodo(valor);
        nuevo.siguiente = tope;
        tope = nuevo;
    };
    
    public void push (int valor) {
        Nodo nuevo = new Nodo(valor);
        nuevo.siguiente = tope;
        tope = nuevo;
    }

    public void pop () {
        if(tope == null){
            return;
        }

        Nodo tempo = tope;

        tope = tope.siguiente;

        tempo.dato = 0;
        tempo.siguiente = null;
    }

    public int peak () {
        return tope.dato;
    }

    public boolean isEmpty (){
        return (tope == null);
    }
}