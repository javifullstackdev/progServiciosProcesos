public class AlmacenTelas {

    private int numeroRollos = 0;
    private final int MAX_ROLLOS = 20;

    // Método para el suministrador:

    public synchronized void depositarRollo (String nombreSuministrador) {

        while (numeroRollos >= MAX_ROLLOS) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        numeroRollos++;

        System.out.println(nombreSuministrador + " deposita rollo de tela -> Total rollos en almacén: " + numeroRollos);

        notifyAll();

    }

    // Método para el costurero:

    public synchronized void cogerRollos (String nombreCosturero) {

        // El costurero necesita 2 unidades para trabajar:
        while (numeroRollos < 2) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Restamos 2 unidades:
        numeroRollos -= 2;

        System.out.println(nombreCosturero + " coge 2 rollos -> Total rollos en almacén: " + numeroRollos);

        notifyAll();
    }

}
