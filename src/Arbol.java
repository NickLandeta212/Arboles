import java.util.LinkedList;
import java.util.Queue;

public class Arbol {

    Nodo raiz;

    public Arbol(){
        raiz=null;
    }

    public void insertar(Nodo actual, Computador dato){
        if (dato.getSerial()<actual.getDatos().getSerial()){
            if (actual.getIzquierdo()==null) //no hay rama
            {
                actual.setIzquierdo(new Nodo(dato));
            }else{ //hay rama
                insertar(actual.getIzquierdo(),dato);
            }
        }else{
            if (actual.getDerecho()==null){
                actual.setDerecho(new Nodo(dato));
            }else{
                insertar(actual.getDerecho(),dato);
            }
        }

    }

    public void insertar(Computador dato){
        if (raiz==null){
            raiz=new Nodo(dato);
        }else{
            insertar(raiz, dato);
        }
    }

    public String inOrden(){
        if (raiz==null)
            return "No hay datos";
        else
                return inOrden(raiz);

    }
    public String inOrden(Nodo actual){
        if (actual != null){
            return inOrden(actual.getIzquierdo())+actual.getDatos().toString()
                    +inOrden(actual.getDerecho());

        }
        return " ";

    }

    public Queue<Nodo> niveles(){
        Queue<Nodo> c1= new LinkedList<>();
        Queue<Nodo> c2= new LinkedList<>();
        c1.add(raiz);
        Nodo aux;

        while (!c1.isEmpty()){
            aux=c1.poll();
            if (aux.getIzquierdo()!=null){
                c1.add(aux.getIzquierdo());
            }
            if (aux.getDerecho()!=null){
                c1.add(aux.getDerecho());
            }
            c2.add(aux);
        }
        return c2;
    }
    public void predefinir(){
        insertar(new Computador(500,"HP",583.55f));
        insertar(new Computador(100,"Lenovo",583.25f));
        insertar(new Computador(400,"MAC",1000.65f));
        insertar(new Computador(600,"Asus",655.54f));
        insertar(new Computador(800,"Omen",542.58f));
        insertar(new Computador(300,"Victus",683.65f));
        insertar(new Computador(200,"Dell",883.52f));
    }
}
