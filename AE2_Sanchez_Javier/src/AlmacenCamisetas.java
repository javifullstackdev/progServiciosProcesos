public class AlmacenCamisetas {

    private int numeroCamisetas = 0;
    private final int MAX_CAMISETAS = 10;

    // Método para el costurero:
    public synchronized void depositarCamiseta (String nombreCosturero) {
        while (numeroCamisetas >= MAX_CAMISETAS) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        numeroCamisetas++;

        System.out.println(nombreCosturero + " confecciona camiseta -> Total camisetas en almacén: " + numeroCamisetas);

        notifyAll();
    }

    // Método para el cliente:
    public synchronized void retirarCamiseta (String nombreCliente) {
        while (numeroCamisetas <= 0) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        numeroCamisetas--;

        System.out.println(nombreCliente + " retira camiseta -> Total camisetas en almacén: " + numeroCamisetas);

        notifyAll();
    }

}
