import java.util.Random;

public class Cliente extends Thread {

    private AlmacenCamisetas almacenCamisetas;
    private Random random = new Random();

    public Cliente (String nombre, AlmacenCamisetas almacenCamisetas) {
        super(nombre);
        this.almacenCamisetas = almacenCamisetas;
    }

    @Override
    public void run() {
        while (true) {
            try {
                // Tiempo entre compras:
                Thread.sleep(random.nextInt(301) + 300);

                // Intentamos comprar:
                almacenCamisetas.retirarCamiseta(this.getName());

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

}
