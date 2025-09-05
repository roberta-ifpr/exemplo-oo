package fila;

import lista.ListaEncadeada;

public class MinhaFila {
    private ListaEncadeada fila = new ListaEncadeada();

    //...
    public void enqueue(T elemento){
        fila.add(0);
    }

    public void dequeue(){
        fila.removeInicio();
    }

}
