package Estructuras;

import Excepciones.PilaDeshacerVaciaException;

public class Pila<T> {
    private Object[] elementos = new Object[50];
    private int tope = -1;
    private static final int CAPACIDAD_INICIAL = 50;

    public Pila() {
    }

    public void apilar(T elemento) {
        if (this.tope == this.elementos.length - 1) {
            this.ampliar();
        }
        this.elementos[++this.tope] = elemento;
    }

    public T desapilar() throws PilaDeshacerVaciaException {
        if (this.estaVacia()) {
            throw new PilaDeshacerVaciaException("La pila esta vacia.");
        }
        Object elemento = this.elementos[this.tope];
        this.elementos[this.tope--] = null;
        return (T) elemento;
    }

    public T verTope() throws PilaDeshacerVaciaException {
        if (this.estaVacia()) {
            throw new PilaDeshacerVaciaException("La pila esta vacia.");
        }
        return (T) this.elementos[this.tope];
    }

    public boolean estaVacia() {
        return this.tope == -1;
    }

    public int getTamanio() {
        return this.tope + 1;
    }

    public void limpiar() {
        for (int i = 0; i <= this.tope; i++) {
            this.elementos[i] = null;
        }
        this.tope = -1;
    }

    private void ampliar() {
        Object[] nuevo = new Object[this.elementos.length * 2];
        for (int i = 0; i < this.elementos.length; i++) {
            nuevo[i] = this.elementos[i];
        }
        this.elementos = nuevo;
    }
}
