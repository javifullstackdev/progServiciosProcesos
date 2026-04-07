package UD_2_Ejemplos.src.Ejemplo2_Runnable;

public class Principal {

    public static void main(String[] args) {
        
        // Creamos los hilos
        HiloCorredor hilo1 = new HiloCorredor("Corredor 1");
        HiloCorredor hilo2 = new HiloCorredor("Corredor 2");

        // Inciamos los hilos
        //hilo1.start();
        //hilo2.start();

        hilo1.getHilo().start();
        hilo2.getHilo().start();

        // Esperamos a que los hilos terminen para finalizar el programa
        try {

            //hilo1.join();
            //hilo2.join();
            
            hilo1.getHilo().join();
            hilo2.getHilo().join();

        } catch (InterruptedException e) {

            System.out.println("La carrera fue interrumpida");
            e.printStackTrace();

        }

        System.out.println("** FIN DE LA CARRERA **");

        // Mostramos el hilo ganador
        System.out.println("El ganador es: " + HiloCorredor.getGanador());

    }

}
