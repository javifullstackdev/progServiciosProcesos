import java.util.Random;

public class Costurero extends Thread {

    private AlmacenTelas almacenTelas;
    private AlmacenCamisetas almacenCamisetas;
    private Random random = new Random();

    // Establecemos el constructor:
    public Costurero (String nombre, AlmacenTelas telas, AlmacenCamisetas camisetas) {

        super(nombre);
        this.almacenTelas = telas;
        this.almacenCamisetas = camisetas;
        
    }

    @Override
    public void run() {
        while (true) {

            try {

                // Comprobamos que hay tela, y de no haber, bloqueamos:
                almacenTelas.cogerRollos(this.getName());

                // Tiempo de trabajo (200 - 400 ms):
                Thread.sleep(random.nextInt(201) + 200);

                // Entregamos el producto final:
                almacenCamisetas.depositarCamiseta(this.getName());

            } catch (InterruptedException e) {

                e.printStackTrace();

            }
            
        }
    }
}
