package algoritmos;

import soporte.Entrada;
import soporte.Recorrido;
import estructuras.NodoDoble;
import estructuras.ListaDoble;
import estructuras.MultiColaCircular;

public class FSCAN {

    private static class Estado {

        Recorrido rec;
        MultiColaCircular mc;
        int espera;
        int atendidas = 0;
        int disparadas = 0;
        int[] despues;
        int[] llegada;
    }

    public static int ejecutar(int cabezal, int max, boolean subiendo,
            int[] inicial, int[] despues, int[] llegada) {
        Estado e = new Estado();
        e.rec = new Recorrido(cabezal, "F-SCAN");
        // 2 colas; cada una con capacidad para todas las peticiones posibles
        e.mc = new MultiColaCircular(2, inicial.length + despues.length);
        e.despues = despues;
        e.llegada = llegada;

        int activa = 1;
        e.espera = 2;
        for (int x : inicial) {
            e.mc.adicionar(activa, x);
        }

        int barrido = 0;
        while (!e.mc.esVacia(activa)) {
            barrido++;
            ListaDoble l = new ListaDoble();
            StringBuilder orden = new StringBuilder();
            while (!e.mc.esVacia(activa)) {
                int x = (Integer) e.mc.eliminar(activa);
                l.adiOrdenado(x);
                orden.append(x).append(' ');
            }
            System.out.println("\n--- Barrido " + barrido + " (cola " + activa + "): "
                    + orden.toString().trim() + "  | direccion: "
                    + (subiendo ? "hacia el mayor" : "hacia el menor"));

            barrer(e, l, max, subiendo);
            subiendo = !subiendo;

            int aux = activa;
            activa = e.espera;
            e.espera = aux;
        }

        if (e.disparadas < despues.length) {
            System.out.println("\nAviso: " + (despues.length - e.disparadas)
                    + " llegada(s) nunca ocurrieron (no hubo tantas peticiones atendidas).");
        }
        return e.rec.terminar(e.atendidas);
    }

    /**
     * Atiende una peticion y revisa si con ella llega alguna peticion nueva.
     */
    private static void atender(Estado e, int valor) {
        e.rec.ir(valor);
        e.atendidas++;
        for (int i = 0; i < e.despues.length; i++) {
            if (e.despues[i] == e.atendidas) {
                e.mc.adicionar(e.espera, e.llegada[i]);
                e.disparadas++;
                System.out.println("   (llega la peticion " + e.llegada[i] + " -> cola en espera)");
            }
        }
    }

    /**
     * Barrido SCAN de la cola activa: hasta el extremo del disco y regreso.
     */
    private static void barrer(Estado e, ListaDoble lista, int max, boolean subiendo) {
        int cabezal = e.rec.getActual();
        NodoDoble r = lista.getP();
        NodoDoble ref = null;

        if (subiendo) {
            while (r != null && Recorrido.v(r) < cabezal) {
                ref = r;
                r = r.getSig();
            }
            for (NodoDoble q = r; q != null; q = q.getSig()) {
                atender(e, Recorrido.v(q));
            }
            if (e.rec.getActual() < max) {
                e.rec.ir(max);
            }
            for (NodoDoble q = ref; q != null; q = q.getAnt()) {
                atender(e, Recorrido.v(q));
            }
        } else {
            while (r != null && Recorrido.v(r) <= cabezal) {
                ref = r;
                r = r.getSig();
            }
            for (NodoDoble q = ref; q != null; q = q.getAnt()) {
                atender(e, Recorrido.v(q));
            }
            if (e.rec.getActual() > 0) {
                e.rec.ir(0);
            }
            for (NodoDoble q = r; q != null; q = q.getSig()) {
                atender(e, Recorrido.v(q));
            }
        }
    }

    public static void main(String[] args) {
        Entrada e = Entrada.leer();
        int total = e.pet.length;

        int m = Entrada.leerEntero("Cuantas peticiones llegan durante la atencion (0-50): ", 0, 50);
        int[] despues = new int[m];
        int[] llegada = new int[m];
        for (int i = 0; i < m; i++) {
            despues[i] = Entrada.leerEntero("Llegada " + (i + 1)
                    + ": aparece despues de atender cuantas peticiones (1-" + (total + m) + "): ", 1, total + m);
            llegada[i] = Entrada.leerEntero("Llegada " + (i + 1) + ": cilindro (0-" + e.max + "): ", 0, e.max);
        }
        ejecutar(e.cabezal, e.max, e.subiendo, e.pet, despues, llegada);
    }
}
