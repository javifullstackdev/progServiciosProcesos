import java.util.LinkedList;
import java.util.Queue;

public class Estanteria {

    // Necesitamos una cola para guardar las comandas, y que ésta tenga una capacidad de 10:

    private Queue<String> colaComandas = new LinkedList<>();

    private final int CAPACIDAD = 10;

    // Creamos un método para los camareros:

    public synchronized void dejarComanda (String comanda, String nombreCamarero) {

        // Si la estantería está llena, el camarero tiene que esperar:

        while (colaComandas.size() == CAPACIDAD) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }    
        }

        // Añadimos la comanda:

        colaComandas.add(comanda);

        // Muestro el mensaje tal y como dice el enunciado:

        System.out.println(nombreCamarero + " deja la comanda (" + comanda + ") -> Total en estantería: " + colaComandas.size());

        // Avisamos a los cocineros:

        notifyAll();
    }

    // Y ahora, creamos el método para los cocineros:

    public synchronized String recogerComanda (String nombreCocinero) {

        // Si no hay comandas, el cocinero tiene que esperar:

        while (colaComandas.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Sacamos la comida:

        String comanda = colaComandas.poll();

        // Mostramos el mensaje:

        System.out.println(nombreCocinero + " recoge comanda (" + comanda + ") -> Total en estantería: " + colaComandas.size());

        // Avisamos a los camareros:

        notifyAll();

        // Devolvemos la comanda al cocinero:

        return comanda;
    }

}
