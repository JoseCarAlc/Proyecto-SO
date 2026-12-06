package algoritmos;

import soporte.Entrada;
import soporte.Recorrido;
import estructuras.NodoDoble;
import estructuras.ListaDoble;

public class LOOK {
    
    public static int ejecutar(int cabezal, int max, boolean subiendo, int[] pet) {
        Recorrido rec = new Recorrido(cabezal, "LOOK");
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
