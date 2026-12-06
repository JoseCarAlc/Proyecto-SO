package estructuras;

public class ListaDobleCircular {

    private NodoDoble p;

    public ListaDobleCircular() {
        this.p = null;
    }

    public NodoDoble getP() {
        return p;
    }

    public void setP(NodoDoble p) {
        this.p = p;
    }

    public void adicionar(Object elem) {
        NodoDoble nuevo = new NodoDoble();
        nuevo.setElem(elem);
        if (getP() == null) {
            nuevo.setSig(nuevo);
            nuevo.setAnt(nuevo);
            setP(nuevo);
        } else {
            NodoDoble ultimo = getP().getAnt();
            ultimo.setSig(nuevo);
            nuevo.setAnt(ultimo);
            nuevo.setSig(getP());
            getP().setAnt(nuevo);
        }
    }

    public void mostrar() {
        if (getP() == null) {
            return;
        }
        NodoDoble r = getP();
        do {
            System.out.println(" << " + r.getElem() + " >> ");
            r = r.getSig();
        } while (r != getP());
    }

}
