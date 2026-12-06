package algoritmos;

import soporte.Entrada;
import soporte.Recorrido;
import estructuras.Pila;

public class LIFO {

    public static int ejecutar(int cabezal, int[] pet) {
        Recorrido rec = new Recorrido(cabezal, "LIFO");

        Pila pila = new Pila(pet.length);
        for (int x : pet) {
            pila.adicionar(x);
        }

        while (!pila.esVacia()) {
            rec.ir((Integer) pila.eliminar());
        }
        return rec.terminar(pet.length);
    }

    public static void main(String[] args) {
        Entrada e = Entrada.leer(false);
        ejecutar(e.cabezal, e.pet);
    }
}
