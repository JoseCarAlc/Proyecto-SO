package estructuras;

import java.util.Scanner;

public class ColaCircular {

    private int max;
    private Object v[];
    private int ini, fin;

    public ColaCircular() {
        this(50);
    }

    public ColaCircular(int max) {
        this.max = max;
        this.v = new Object[max + 1];
        ini = fin = 0;
    }

    public int nroElem() {
        if (ini == 0 && fin == 0) {
            return 0;
        } else {
            if (fin > ini) {
                return fin - ini;
            } else {
                return max - ini + fin;
            }
        }
    }

    public boolean esVacia() {
        return nroElem() == 0;
    }

    public boolean esLlena() {
        return nroElem() == max;
    }

    public void adicionar(Object elem) {
        if (!esLlena()) {
            if (fin == max) {
                fin = 1;
            } else {
                fin = fin + 1;
            }
            v[fin] = elem;
        } else {
            System.out.println("Cola llena!!!");
        }
    }

    public Object eliminar() {
        Object elem = null;
        if (!esVacia()) {
            ini = ini + 1;
            elem = v[ini];
            if (ini == fin) {
                ini = fin = 0;
            } else if (ini == max) {
                ini = 0;
            }
        } else {
            System.out.println("Cola Vacia");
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
        int n = nroElem();
        for (int i = 1; i <= n; i++) {
            Object elem = eliminar();
            System.out.println(elem); // toString
            // px.mostrar();
            adicionar(elem);
        }
    }

    public void vaciar(ColaCircular z) {
        if (z == this) {
            return;
        }

        while (!z.esVacia()) {
            adicionar(z.eliminar());
        }
    }
}
