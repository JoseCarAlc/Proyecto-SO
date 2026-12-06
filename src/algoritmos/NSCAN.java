package algoritmos;

import soporte.Entrada;
import soporte.Recorrido;
import estructuras.NodoDoble;
import estructuras.ListaDoble;
import estructuras.ColaCircular;

public class NSCAN {

    public static int ejecutar(int cabezal, int max, boolean subiendo, int n, int[] pet) {
        Recorrido rec = new Recorrido(cabezal, "SCAN de N pasos, N = " + n);

        ColaCircular cola = new ColaCircular(pet.length);
        for (int x : pet) {
            cola.adicionar(x);
        }

        int lote = 0;
        while (!cola.esVacia()) {
            lote++;
            ListaDoble l = new ListaDoble();
            StringBuilder orden = new StringBuilder();
            int tam = 0;
            while (!cola.esVacia() && tam < n) {
                int x = (Integer) cola.eliminar();
                l.adiOrdenado(x);
                orden.append(x).append(' ');
                tam++;
            }
            System.out.println("\n--- Lote " + lote + " (llegada): " + orden.toString().trim()
                    + "  | direccion: " + (subiendo ? "hacia el mayor" : "hacia el menor"));

            barrer(rec, l, max, subiendo);
            subiendo = !subiendo;
        }
        return rec.terminar(pet.length);
    }

    /**
     * Barrido SCAN de un lote: hasta el extremo del disco y regreso.
     */
    private static void barrer(Recorrido rec, ListaDoble lista, int max, boolean subiendo) {
        int cabezal = rec.getActual();
        NodoDoble r = lista.getP();
        NodoDoble ref = null;

        if (subiendo) {
            // ref = ultimo nodo < cabezal, r = primer nodo >= cabezal
            while (r != null && Recorrido.v(r) < cabezal) {
                ref = r;
                r = r.getSig();
            }
            for (NodoDoble q = r; q != null; q = q.getSig()) {
                rec.ir(Recorrido.v(q));
            }
            if (rec.getActual() < max) {
                rec.ir(max);
            }
            for (NodoDoble q = ref; q != null; q = q.getAnt()) {
                rec.ir(Recorrido.v(q));
            }
        } else {
            while (r != null && Recorrido.v(r) <= cabezal) {
                ref = r;
                r = r.getSig();
            }
            for (NodoDoble q = ref; q != null; q = q.getAnt()) {
                rec.ir(Recorrido.v(q));
            }
            if (rec.getActual() > 0) {
                rec.ir(0);
            }
            for (NodoDoble q = r; q != null; q = q.getSig()) {
                rec.ir(Recorrido.v(q));
            }
        }
    }

    public static void main(String[] args) {
        Entrada e = Entrada.leer();
        int n = Entrada.leerEntero("Tamano del lote N (1-" + e.pet.length + "): ", 1, e.pet.length);
        ejecutar(e.cabezal, e.max, e.subiendo, n, e.pet);
    }
}
