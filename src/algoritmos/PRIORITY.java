package algoritmos;

import soporte.Entrada;
import soporte.Recorrido;
import estructuras.MultiColaCircular;

public class PRIORITY {

    public static int ejecutar(int cabezal, int[] pet, int[] prio, int niveles) {
        Recorrido rec = new Recorrido(cabezal, "Prioridad");

        MultiColaCircular mc = new MultiColaCircular(niveles, pet.length);
        for (int i = 0; i < pet.length; i++) {
            mc.adicionar(prio[i], pet[i]);
        }

        for (int nivel = 1; nivel <= niveles; nivel++) {
            if (!mc.esVacia(nivel)) {
                System.out.println("\n--- Prioridad " + nivel + " ---");
            }
            while (!mc.esVacia(nivel)) {
                rec.ir((Integer) mc.eliminar(nivel));
            }
        }
        return rec.terminar(pet.length);
    }

    public static void main(String[] args) {
        Entrada e = Entrada.leer(false);
        int niveles = Entrada.leerEntero("Niveles de prioridad (1-50): ", 1, 50);
        int[] prio = new int[e.pet.length];
        for (int i = 0; i < prio.length; i++) {
            prio[i] = Entrada.leerEntero("Prioridad de la peticion " + (i + 1)
                    + " (1 = la mas alta, " + niveles + " = la mas baja): ", 1, niveles);
        }
        ejecutar(e.cabezal, e.pet, prio, niveles);
    }
}
