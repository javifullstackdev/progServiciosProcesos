package Ejercicio1;

public class HiloColecta  extends Thread {

    // Atributo el objeto compartido por todos los hilos
    private Colecta colecta;

    // Constructor
    public HiloColecta(String nombre, Colecta colecta) {
        super(nombre);
        this.colecta = colecta;
    }

    @Override
    public void run() {
        
        // Bucle hasta que se alcance la recaudación máxima
        while (colecta.getRecaudacion() < colecta.getMaximoRecaudacion()) {

            // Generamos aleatorios: entre 100 y 500ms
            int espera = (int) (Math.random() * 401) + 100;
            int cantidad = (int) (Math.random() * 46) + 5;
            
            colecta.addRecaudacion(cantidad);
            System.out.println(getName() + " ha recaudado " + cantidad);

            try {
                Thread.sleep(espera);
            } catch (InterruptedException e) {
                System.out.println("Error en la ejecución del hilo " + this.getName());
                e.printStackTrace();
            }
        }

        System.out.println("Ha finalizado " + getName());
        
    }

}
