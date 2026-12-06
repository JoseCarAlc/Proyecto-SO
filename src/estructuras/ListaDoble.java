package estructuras;

public class ListaDoble {

    private NodoDoble p;

    public ListaDoble() {
        this.p = null;
    }

    public NodoDoble getP() {
        return p;
    }

    public void setP(NodoDoble p) {
        this.p = p;
    }

    public void adiPrincipio(Object elem) {
        NodoDoble nuevo = new NodoDoble();
        nuevo.setElem(elem);
        if (getP() == null) {
            setP(nuevo);
        } else {
            nuevo.setSig(getP());
            getP().setAnt(nuevo);
            setP(nuevo);
        }
    }

    public void adiFinal(Object elem) {
        NodoDoble nuevo = new NodoDoble();
        nuevo.setElem(elem);
        if (getP() == null) {
            setP(nuevo);
        } else {
            NodoDoble r = getP();
            while (r.getSig() != null) {
                r = r.getSig();
            }
            r.setSig(nuevo);
            nuevo.setAnt(r);
        }
    }

    public boolean eliminar(Object elem) {
        NodoDoble r = getP();
        while (r != null && !r.getElem().equals(elem)) {
            r = r.getSig();
        }
        if (r == null) {
            return false;
        }
        if (r.getAnt() == null) {
            setP(r.getSig());
        } else {
            r.getAnt().setSig(r.getSig());
        }
        if (r.getSig() != null) {
            r.getSig().setAnt(r.getAnt());
        }
        return true;
    }

    public void adiOrdenado(int valor) {
        NodoDoble nuevo = new NodoDoble();
        nuevo.setElem(valor);
        NodoDoble r = getP(), ant = null;
        while (r != null && (Integer) r.getElem() < valor) {
            ant = r;
            r = r.getSig();
        }
        nuevo.setSig(r);
        nuevo.setAnt(ant);
        if (r != null) {
            r.setAnt(nuevo);
        }
        if (ant == null) {
            setP(nuevo);
        } else {
            ant.setSig(nuevo);
        }
    }

    public void mostrar() {
        NodoDoble r = getP();
        while (r != null) {
            System.out.println(" << " + r.getElem() + " >> ");
            r = r.getSig();
        }
    }
}
