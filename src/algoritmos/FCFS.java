package algoritmos;

import java.util.Scanner;
import estructuras.ColaCircular;

public class FCFS {

    public static int ejecutar(int cabezal, ColaCircular cola) {
        int n = cola.nroElem();
        int actual = cabezal;
        int total = 0;

        System.out.println("\nRecorrido del cabezal (FCFS):");
        System.out.println("Inicio en " + actual);

        while (!cola.esVacia()) {
            int siguiente = (Integer) cola.eliminar();
            int mov = Math.abs(siguiente - actual);
            total += mov;
            System.out.println(actual + " -> " + siguiente + "  | movimiento: " + mov);
            actual = siguiente;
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

        ColaCircular cola = new ColaCircular();
        System.out.println("Ingrese las peticiones (cilindros), en orden de llegada:");
        for (int i = 1; i <= n; i++) {
            System.out.print("Peticion " + i + ": ");
            cola.adicionar(sc.nextInt()); // se guarda como Integer
        }

        ejecutar(cabezal, cola);
    }

}
