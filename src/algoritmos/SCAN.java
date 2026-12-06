package algoritmos;

import soporte.Entrada;
import soporte.Recorrido;
import estructuras.NodoDoble;
import estructuras.ListaDoble;

public class SCAN {

    public static int ejecutar(int cabezal, int max, boolean subiendo, int[] pet) {
        Recorrido rec = new Recorrido(cabezal, "SCAN");
        ListaDoble lista = Recorrido.ordenar(pet);
        NodoDoble r = lista.getP();
        NodoDoble ref = null;

        if (subiendo) {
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
        return rec.terminar(pet.length);
    }
    
    public static void main(String[] args) {
        Entrada e = Entrada.leer();
        ejecutar(e.cabezal, e.max, e.subiendo, e.pet);
    }
}
