package soporte;

import java.util.Scanner;

public class Entrada {

    private static final Scanner sc = new Scanner(System.in);

    public int max;
    public int cabezal;
    public int[] pet;
    public boolean subiendo;

    public static int leerEntero(String mensaje, int min, int max) {
        int x;
        do {
            System.out.print(mensaje);
            x = sc.nextInt();
        } while (x < min || x > max);
        return x;
    }

    public static Entrada leer() {
        return leer(true);
    }

    public static Entrada leer(boolean pedirDireccion) {
        Entrada e = new Entrada();
        e.max = leerEntero("Cilindro maximo del disco (el minimo es 0): ", 1, 100000);
        e.cabezal = leerEntero("Posicion inicial del cabezal (0-" + e.max + "): ", 0, e.max);
        int n = leerEntero("Numero de peticiones (1-50): ", 1, 50);
        e.pet = new int[n];
        System.out.println("Ingrese las peticiones (0-" + e.max + "):");
        for (int i = 0; i < n; i++) {
            e.pet[i] = leerEntero("Peticion " + (i + 1) + ": ", 0, e.max);
        }
        e.subiendo = true;
        if (pedirDireccion) {
            int dir = leerEntero("Direccion inicial (1 = hacia el cilindro mayor, 2 = hacia el menor): ", 1, 2);
            e.subiendo = (dir == 1);
        }
        return e;
    }
}
