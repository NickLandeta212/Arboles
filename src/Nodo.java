public class Nodo {
    private Computador datos ;
    private Nodo izquierdo;
    private Nodo derecho;

    public Nodo(Computador datos) {
        this.datos = datos;
        izquierdo=derecho=null;
    }

    public Computador getDatos() {
        return datos;
    }

    public void setDatos(Computador datos) {
        this.datos = datos;
    }

    public Nodo getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(Nodo izquierdo) {
        this.izquierdo = izquierdo;
    }

    public Nodo getDerecho() {
        return derecho;
    }

    public void setDerecho(Nodo derecho) {
        this.derecho = derecho;
    }
}
