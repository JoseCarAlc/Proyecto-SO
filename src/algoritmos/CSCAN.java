package algoritmos;

import soporte.Entrada;
import soporte.Recorrido;
import estructuras.NodoDoble;
import estructuras.ListaDoble;
import estructuras.ListaDobleCircular;

public class CSCAN {

    public static int ejecutar(int cabezal, int max, boolean subiendo, int[] pet) {
        Recorrido rec = new Recorrido(cabezal, "C-SCAN");
        ListaDoble ordenada = Recorrido.ordenar(pet);

        ListaDobleCircular c = new ListaDobleCircular();
        for (NodoDoble q = ordenada.getP(); q != null; q = q.getSig()) {
            c.adicionar(Recorrido.v(q));
        }

        int n = pet.length;
        boolean envuelto = false;
        NodoDoble s = c.getP();
        int i = 0;

        if (subiendo) {
            while (i < n && Recorrido.v(s) < cabezal) {
                s = s.getSig();
                i++;
            }
            for (int k = 0; k < n; k++) {
                int val = Recorrido.v(s);
                if (!envuelto && val < cabezal) {
                    envuelto = true;
                    if (rec.getActual() != max) {
                        rec.ir(max);
                    }
                    rec.saltar(0);
                }
                rec.ir(val);
                s = s.getSig();
            }
            if (!envuelto && rec.getActual() < max) {
                rec.ir(max);
            }
        } else {
            while (i < n && Recorrido.v(s) <= cabezal) {
                s = s.getSig();
                i++;
            }
            s = s.getAnt();
            for (int k = 0; k < n; k++) {
                int val = Recorrido.v(s);
                if (!envuelto && val > cabezal) {
                    envuelto = true;
                    if (rec.getActual() != 0) {
                        rec.ir(0);
                    }
                    rec.saltar(max);
                }
                rec.ir(val);
                s = s.getAnt();
            }
            if (!envuelto && rec.getActual() > 0) {
                rec.ir(0);
            }
        }
        return rec.terminar(n);
    }

    public static void main(String[] args) {
        Entrada e = Entrada.leer();
        ejecutar(e.cabezal, e.max, e.subiendo, e.pet);
    }
}
