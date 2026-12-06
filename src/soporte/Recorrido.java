package soporte;

import estructuras.NodoDoble;
import estructuras.ListaDoble;

public class Recorrido {

    public static final boolean CONTAR_SALTO = true;

    private int actual;
    private int total = 0;

    public Recorrido(int cabezal, String nombre) {
        this.actual = cabezal;
        System.out.println("\nRecorrido del cabezal (" + nombre + "):");
        System.out.println("Inicio en " + actual);
    }

    public int getActual() {
        return actual;
    }

    /**
     * Mueve el cabezal hasta destino y suma la distancia recorrida.
     */
    public void ir(int destino) {
        int mov = Math.abs(destino - actual);
        total += mov;
        System.out.println(actual + " -> " + destino + "   | movimiento: " + mov);
        actual = destino;
    }

    /**
     * Salto de retorno de C-SCAN / C-LOOK.
     */
    public void saltar(int destino) {
        int mov = Math.abs(destino - actual);
        if (CONTAR_SALTO) {
            total += mov;
        }
        System.out.println(actual + " => " + destino + "   | salto de retorno: " + mov
                + (CONTAR_SALTO ? "" : " (no se cuenta)"));
        actual = destino;
    }

    public int terminar(int n) {
        System.out.println("\nMovimiento total: " + total);
        if (n > 0) {
            System.out.printf("Movimiento promedio: %.2f%n", (double) total / n);
        }
        return total;
    }

    public static int v(NodoDoble nodo) {
        return (Integer) nodo.getElem();
    }

    public static ListaDoble ordenar(int[] peticiones) {
        ListaDoble lista = new ListaDoble();
        for (int x : peticiones) {
            lista.adiOrdenado(x);
        }
        return lista;
    }
}
