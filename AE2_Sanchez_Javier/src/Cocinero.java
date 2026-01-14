import java.util.Random;

public class Cocinero  extends Thread {

    private Estanteria estanteria;
    private Random random = new Random();

    public Cocinero (String nombre, Estanteria estanteria) {
        super(nombre);
        this.estanteria = estanteria;
    }

    @Override
    public void run() {
        while (true) {
            try {

                // Coge una comanda si la estantería no está vacía:
                String comanda = estanteria.recogerComanda(this.getName());

                // Simulamos el tiempo de cocina (250 - 350 ms):
                Thread.sleep(random.nextInt(101) + 250);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
