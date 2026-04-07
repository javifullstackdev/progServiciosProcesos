package Ejercicio1;

public class PrincipalColecta {

    // Constante con el número de hilos colectores
    private static final int NUM_HILOS = 4;

    public static void main(String[] args) {

        // Creamos el objeto compartido
        Colecta colecta = new Colecta(2000);

        // Vector con todos los hilos
        Thread[] hilos = new Thread[NUM_HILOS];

        // Creamos los hilos
        for(int i = 1; i <= NUM_HILOS; i++) {
            HiloColecta hilo = new HiloColecta("Colecta " + i, colecta);
            hilos[i - 1] = hilo;
            hilo.start();
        }

        // Esperamos a que todos los hilos finalicen
        for(Thread h : hilos) {
            try {
                h.join();
            } catch (InterruptedException e) {
    
                System.out.println("Error en la ejecución del hilo " + h.getName());
                e.printStackTrace();
            }
        }

        // Cuando finalicen todos los hilos ponemos los mensajes
        System.out.println("Finalizada la colecta");
        System.out.println("Recaudación total: " + colecta.getRecaudacion());
        System.out.println("Número de ingresos: " + colecta.getNumeroIngresos());
    }

}
