package algoritmos;

import java.util.Random;
import soporte.Entrada;
import soporte.Recorrido;
import estructuras.NodoDoble;
import estructuras.ListaDoble;

public class RSS {

    public static int ejecutar(int cabezal, int[] pet, Random rnd) {
        Recorrido rec = new Recorrido(cabezal, "RSS (seleccion aleatoria)");

        ListaDoble lista = new ListaDoble();
        for (int x : pet) {
            lista.adiFinal(x);
        }

        int quedan = pet.length;
        while (quedan > 0) {
            int k = rnd.nextInt(quedan);
            NodoDoble r = lista.getP();
            for (int j = 0; j < k; j++) {
                r = r.getSig();
            }
            int valor = Recorrido.v(r);
            lista.eliminar(valor);
            quedan--;
            rec.ir(valor);
        }
        return rec.terminar(pet.length);
    }

    public static void main(String[] args) {
        Entrada e = Entrada.leer(false);
        ejecutar(e.cabezal, e.pet, new Random());
    }
}
