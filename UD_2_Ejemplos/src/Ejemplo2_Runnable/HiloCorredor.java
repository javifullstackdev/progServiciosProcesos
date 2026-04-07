package UD_2_Ejemplos.src.Ejemplo2_Runnable;

import java.util.Random;

public class HiloCorredor implements Runnable {

    // Como atributo tendrá un Thread para poder asignarle un nombre al hilo
    private Thread hilo;

    // Atributo estático para almacenar el nombre del ganador
    private static String ganador = null;

    public HiloCorredor(String nombre) {
        hilo = new Thread(this, nombre);
    }

    @Override
    public void run() {

        Random random = new Random();

        // Implementamos la lógica del hilo
            System.out.println("Empieza carrera " + hilo.getName());

            for(int km=0; km <= 5; km++) {
                System.out.println(hilo.getName() + " va por el km " + km);
                try {
                    Thread.sleep(1000 + random.nextInt(1000));

                } catch (InterruptedException e) {
                    
                    e.printStackTrace();
                }
            }
            
            System.out.println("Termina carrera " + hilo.getName());

            // Si no ha llegado nadie a la meta
            if(ganador == null) {
                ganador = hilo.getName();
            }

    }

    public Thread getHilo() {
        return  this.hilo;
    }

    public static String getGanador() {
        return ganador;
    }

}
