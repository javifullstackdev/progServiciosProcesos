package Ejercicio2;

public class HiloConsumidor extends Thread {

    // Atributo el objeto compartido por todos los hilos
    private Colecta colecta;

    // Constructor
    public HiloConsumidor(String nombre, Colecta colecta) {
        super(nombre);
        this.colecta = colecta;
    }

    @Override
    public void run() {
        
        // Bucle hasta que se alcance la recaudación máxima
        while (true) {

            // Generamos aleatorios: entre 100 y 400
            int espera = (int) (Math.random() * 281) + 20;
            int cantidad = (int) (Math.random() * 301) + 100;
            
            colecta.sacarRecaudacion(cantidad);
            System.out.println(getName() + " ha sacado " + cantidad);

            try {
                Thread.sleep(espera);
            } catch (InterruptedException e) {
                System.out.println("Error en la ejecución del hilo " + this.getName());
                e.printStackTrace();
            }
        }
        
    }

}
