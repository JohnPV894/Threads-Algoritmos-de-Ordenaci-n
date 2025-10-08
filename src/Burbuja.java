import java.util.concurrent.TimeUnit;
import java.util.Arrays;
public class Burbuja extends Thread{

    /*
    revisando cada elemento de la lista con el siguiente, intercambiándolos de posición si están en el orden equivocado.
    Este proceso se repite varias veces hasta que la lista completa está ordenada.
   */
    private int[] lista ;

    public Burbuja(int[] lista) {
        this.lista = lista;
    }

    @Override
    public void run(){
        long tiempoInicio = System.nanoTime();
        System.out.println("El metodo Burbuja empezo a ordenar");
        int[] listaOrd = ordenarLista();
        long tiempoFin = System.nanoTime();
        long duracion = (tiempoFin-tiempoInicio);
        StringBuilder listString = new StringBuilder("[");
        for (int i = 0; i < listaOrd.length; i++) {
            listString.append(listaOrd[i]+",");
        }
        listString.append("]");
        System.out.println("\n"+"Burbuja de ordenar, tiempo en segundos:"+ (duracion/1000000) +"\n"+"LISTA ORDENADA:"+listString);



    }

    public int[] ordenarLista(){
        int[] listaOrdenada = getLista(); // Obtenemos una copia de la lista original
        int n = listaOrdenada.length;
        boolean intercambiado;

        for (int i = 0; i < n - 1; i++) {
            intercambiado = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (listaOrdenada[j] > listaOrdenada[j + 1]) {
                    // Intercambio
                    int temp = listaOrdenada[j];
                    listaOrdenada[j] = listaOrdenada[j + 1];
                    listaOrdenada[j + 1] = temp;
                    intercambiado = true;
                }
            }
            if (!intercambiado) break;
        }
        return listaOrdenada; // Devolvemos la copia ya ordenada
    }

    public int[] getLista() {
        return lista;
    }

    public void setLista(int[] lista) {
        this.lista = lista;
    }
}
