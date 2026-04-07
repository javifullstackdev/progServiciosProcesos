package UD_2_Ejemplos.src.Ejemplo1_Thread;

import java.util.Random;

public class HiloCorredor extends Thread {

    private static String ganador;

    public HiloCorredor(String nombre) {
        super(nombre);
    }

    // Sobreescribimos el método run() de la clase Thread
    @Override
    public void run() {

        Random random = new Random();

        // Implementamos la lógica del hilo
            System.out.println("Empieza carrera " + this.getName());

            for(int km=0; km <= 5; km++) {
                System.out.println(this.getName() + " va por el km " + km);
                try {
                    Thread.sleep(1000 + random.nextInt(1000));

                } catch (InterruptedException e) {
                    
                    e.printStackTrace();
                }
            }
            
            System.out.println("Termina carrera " + this.getName());

            // Si no ha llegado nadie a la meta
            if(ganador == null) {
                ganador = this.getName();
            }
    }

    // Método estático para que el hilo principal pueda acceder a la variable ganador
    public static String getGanador() {
        return ganador;
    }
        
}
