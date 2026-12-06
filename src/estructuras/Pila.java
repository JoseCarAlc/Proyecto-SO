package estructuras;

import java.util.Scanner;

public class Pila {

    private int max;
    private Object v[];
    private int tope;

    public Pila() {
        this(50);
    }

    public Pila(int max) {
        this.max = max;
        this.v = new Object[max + 1];
        this.tope = 0;
    }

    public boolean esVacia() {
        return (tope == 0);
    }

    public boolean esLlena() {
        return (tope == max);
    }

    public int nroElem() {
        return (tope);
    }

    public void adicionar(Object elem) {
        if (!esLlena()) {
            v[tope + 1] = elem;
            tope++;
        } else {
            System.out.println("Pila llena");
        }
    }

    public Object eliminar() {
        Object elem = null;
        if (!esVacia()) {
            elem = v[tope];
            tope = tope - 1;
        } else {
            System.out.println("Pila vacia");
        }
        return elem;
    }

    public void llenar(int n) {
        Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= n; i++) {
            Object elem = sc.next();
            adicionar(elem);
        }
    }

    public void mostrar() {
        Pila aux = new Pila();
        while (!esVacia()) {
            Object elem = eliminar();
            System.out.println(elem); // toString
            //px.mostrar();
            aux.adicionar(elem);
        }
        vaciar(aux);
    }

    public void vaciar(Pila z) {
        if (z == this) {
            return;
        }

        while (!z.esVacia()) {
            adicionar(z.eliminar());
        }
    }
}
