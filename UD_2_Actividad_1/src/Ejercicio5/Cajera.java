package Ejercicio5;

public class Cajera extends Thread {

    private Cliente cliente;
    private long tiempoInicio;

    // Constructor
    public Cajera(String nombre, Cliente cliente) {
        super(nombre);
        this.cliente = cliente;
        this.tiempoInicio = System.currentTimeMillis();
    }

    @Override
    public void run() {
        System.out.println("Cajera " + getName() + " comienza la compra del cliente " + cliente.getNombre() + " Tiempo: " + tiempoTranscurrido(tiempoInicio));

        // Recorremos los productos del cliente
        int producto = 1;
        for(int tiempo : cliente.getProductos()) {
            esperarXsegundos(tiempo);
            System.out.println("Cajera " + getName() + " ha procesado el producto " + producto + " con tiempo de " + tiempo + " segundos del cliente " + cliente.getNombre() + " Tiempo: " + tiempoTranscurrido(tiempoInicio));
            producto++;
        }
        
        System.out.println("Cajera " + getName() + " ha terminado de procesar al cliente " + cliente.getNombre() + " Tiempo total: " + tiempoTranscurrido(tiempoInicio));
    }

    private void esperarXsegundos(int segundos) {
        try {
            Thread.sleep(segundos * 1000);
        } catch (InterruptedException e) {
            System.out.println("Error en la ejecución del hilo " + this.getName());
            e.printStackTrace();
        }
    }

    private long tiempoTranscurrido(long tiempoProd) {
        return (System.currentTimeMillis() - this.tiempoInicio) / 1000;

    }
}
