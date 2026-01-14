import java.util.Random;

public class Camarero extends Thread {

    private Estanteria estanteria;

    // Numeramos las comandas:
    private int contadorComandas = 1;

    private Random random = new Random();

    public Camarero (String nombre, Estanteria estanteria) {

        // Asigno el nombre al hilo:
        super(nombre);

        this.estanteria = estanteria;

    }

    @Override
    public void run() {

        // Generamos comandas de forma indefinida:
        while (true) {
            try {

                // Genero tiempos aleatorios (200 - 400 ms):
                Thread.sleep(random.nextInt(201) + 200);

                // Creamos la comanda:
                String nombreComanda = this.getName() + " - Comanda " + contadorComandas;
                contadorComandas++;

                // La dejamos en la estantería (Siempre y cuando no esté llena):
                estanteria.dejarComanda(nombreComanda, this.getName());

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

}
