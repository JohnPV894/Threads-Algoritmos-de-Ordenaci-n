import java.lang.reflect.Array;
import java.util.concurrent.TimeUnit;
import java.util.Arrays;
public class Rapido extends Thread{

    /*
    El quicksort se encarga de utilizar el metodo divide y venceras pilla un numero al azar de la lista que se quiere ordenar
    (el ultimo usualmente) y divide la lista de tal forma que todos los numeros mayores queden a la derecha y todos los menores
    al pivote queden a la izquieras asi recursivamente hasta que las listas sean tan pequeñas que tenga 0 o 1 elemento
    y se supone que para este punto ya estaran ordenadas
    */
    private int[] lista ;

    public Rapido(int[] lista) {
        this.lista = lista;
    }
    @Override
    public void run(){
        long tiempoInicio = System.nanoTime();
        System.out.println("El metodo Quicksort empezo a ordenar");
        int[] listaOrd = ordenarLista();
        long tiempoFin = System.nanoTime();
        long duracion = (tiempoFin-tiempoInicio);
        StringBuilder listString = new StringBuilder("[");
        for (int i = 0; i < listaOrd.length; i++) {
            listString.append(listaOrd[i]+",");
        };
        listString.append("]");
        System.out.println("\n"+"Quicksort termino de ordenar, tiempo segundos:"+ (duracion/1000000)  +"\n"+"LISTA ORDENADA:"+listString);

    }

    public int[] ordenarLista() {
        int[] listaOrdenada = getLista();
        quickSortRecursivo(listaOrdenada, 0, listaOrdenada.length - 1);
        return listaOrdenada;
    }

    public int[] getLista() {
        return lista;
    }

    public void setLista(int[] lista) {
        this.lista = lista;
    }



    // Método recursivo privado
    private void quickSortRecursivo(int[] array, int inicio, int fin) {
        if (inicio < fin) {
            int indicePivote = particion(array, inicio, fin);
            quickSortRecursivo(array, inicio, indicePivote - 1);
            quickSortRecursivo(array, indicePivote + 1, fin);
        }
    }

    // Método de partición (igual que en el ejemplo anterior)
    private int particion(int[] array, int inicio, int fin) {
        int pivote = array[fin];
        int i = (inicio - 1);
        for (int j = inicio; j < fin; j++) {
            if (array[j] <= pivote) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
        int temp = array[i + 1];
        array[i + 1] = array[fin];
        array[fin] = temp;
        return i + 1;
    }

}
