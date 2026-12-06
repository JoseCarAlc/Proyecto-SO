package estructuras;

public class MultiColaCircular {

    private int np;
    private ColaCircular v[];

    /**
     * 50 colas de capacidad 50 (como antes); np queda en 0 hasta usar setNp.
     */
    public MultiColaCircular() {
        crear(50, 50);
    }

    /**
     * np colas, cada una con capacidad para 'capacidad' elementos.
     */
    public MultiColaCircular(int np, int capacidad) {
        crear(np, capacidad);
        this.np = np;
    }

    private void crear(int cantidad, int capacidad) {
        v = new ColaCircular[cantidad + 1];
        for (int i = 1; i <= cantidad; i++) {
            v[i] = new ColaCircular(capacidad);
        }
    }

    public int getNp() {
        return np;
    }

    public void setNp(int np) {
        this.np = np;
    }

    public boolean esVacia(int i) {
        return v[i].esVacia();
    }

    public boolean esLlena(int i) {
        return v[i].esLlena();
    }

    public int nroElem(int i) {
        return v[i].nroElem();
    }

    public Object eliminar(int i) {
        return v[i].eliminar();
    }

    public void adicionar(int i, Object elem) {
        v[i].adicionar(elem);
    }

    public void mostrar(int i) {
        v[i].mostrar();
    }

    public void mostrar() {
        for (int i = 1; i <= np; i++) {
            v[i].mostrar();
        }
    }

    public void vaciar(int i, ColaCircular z) {
        v[i].vaciar(z);
    }

    public void vaciar(int i, int j) {
        v[i].vaciar(v[j]);
    }
}
