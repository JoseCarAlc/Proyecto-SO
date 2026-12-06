package algoritmos;

import java.util.Scanner;
import estructuras.NodoDoble;
import estructuras.ListaDoble;

public class SSTF {

    public static int ejecutar(int cabezal, ListaDoble lista, int n) {
        int actual = cabezal;
        int total = 0;

        System.out.println("\nRecorrido del cabezal (SSTF):");
        System.out.println("Inicio en " + actual);

        while (lista.getP() != null) {
            NodoDoble r = lista.getP();
            int mejor = (Integer) r.getElem();
            int mejorDist = Math.abs(mejor - actual);
            while (r != null) {
                int valor = (Integer) r.getElem();
                int dist = Math.abs(valor - actual);
                if (dist < mejorDist) {
                    mejor = valor;
                    mejorDist = dist;
                }
                r = r.getSig();
            }

            lista.eliminar(mejor);
            total += mejorDist;
            System.out.println(actual + " -> " + mejor + "   | movimiento: " + mejorDist);
            actual = mejor;
        }

        System.out.println("\nMovimiento total: " + total);
        if (n > 0) {
            System.out.printf("Movimiento promedio: %.2f%n", (double) total / n);
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Posicion inicial del cabezal: ");
        int cabezal = sc.nextInt();

        int n;
        do {
            System.out.print("Numero de peticiones (1-50): ");
            n = sc.nextInt();
        } while (n < 1 || n > 50);

        ListaDoble lista = new ListaDoble();
        System.out.println("Ingrese las peticiones (cilindros):");
        for (int i = 1; i <= n; i++) {
            System.out.print("Peticion " + i + ": ");
            lista.adiFinal(sc.nextInt());
        }

        ejecutar(cabezal, lista, n);
    }

}
