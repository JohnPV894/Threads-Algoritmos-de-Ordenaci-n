import java.util.concurrent.TimeUnit;
import java.util.Arrays;
public class Insercion extends Thread{

    /*
    Crea una nueva lista con el primer elemento de la lista desordenada luego coge el primer elemento de la lista
    desordenada y lo inserta en la lista ordenada en orden asi sucesivamente hasta que la nueva lista este ordenada
    en esencia como ordenadar un maso de cartas
    */

    private int[] lista ;

    public Insercion(int[] lista) {
        this.lista = lista;
    }

    @Override
    public void run(){
        long tiempoInicio = System.nanoTime();
        System.out.println("El metodo Insercion empezo a ordenar");
        int[] listaOrd = ordenarLista();

        long tiempoFin = System.nanoTime();
        long duracion = (tiempoFin-tiempoInicio);
        StringBuilder listString = new StringBuilder("[");
        for (int i = 0; i < listaOrd.length; i++) {
            listString.append(listaOrd[i]+",");
        }
        listString.append("]");
        System.out.println("\n"+"Insercion termino de ordenar, tiempo en segundos:"+ (duracion/1000000) +"\n"+"LISTA ORDENADA:"+listString);

    }

    public int[] ordenarLista(){
        int[] listaOrdenada = getLista();
        int n = listaOrdenada.length;

        for (int i = 1; i < n; ++i) {
            int clave = listaOrdenada[i];
            int j = i - 1;

            while (j >= 0 && listaOrdenada[j] > clave) {
                listaOrdenada[j + 1] = listaOrdenada[j];
                j = j - 1;
            }
            listaOrdenada[j + 1] = clave;
        }
        return listaOrdenada;
    }

    public int[] getLista() {
        return lista;
    }

    public void setLista(int[] lista) {
        this.lista = lista;
    }
}
