import java.util.Random;

public class Suministrador extends Thread {

    private AlmacenTelas almacenTelas;
    private Random random = new Random();

    public Suministrador (String nombre, AlmacenTelas almacenTelas) {
        super(nombre);
        this.almacenTelas = almacenTelas;
    }

    @Override
    public void run() {
        while (true) {
            try {
                // Simulamos el tiempo:
                Thread.sleep(random.nextInt(201) + 100);

                // Intentamos dejar el rollo:
                almacenTelas.depositarRollo(this.getName());

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

}
