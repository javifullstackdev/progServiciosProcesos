package Ejercicio4;

import java.util.concurrent.ThreadLocalRandom;

public class HiloLiebre implements Runnable {

    private int casillaFin;
    private int casillaActual;
    private Thread hilo;

    public HiloLiebre(int casillaFin) {
        this.casillaActual = 1;
        this.casillaFin = casillaFin;
        this.hilo = new Thread(this, "Liebre");
        hilo.start();
    }

    @Override
    public void run() {

        do {

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                
                e.printStackTrace();
            }

            // Número aleatorio entre 0 y 100
            int aleatorio = ThreadLocalRandom.current().nextInt(0, 101);

            if (aleatorio <= 40) {
                System.out.println("Liebre - Se ha dormido: " + casillaActual);
            } else if (aleatorio <= 60) {
                casillaActual += 9;
                System.out.println("Liebre - Avance rápido: " + casillaActual);
            } else if (aleatorio <= 80) {
                casillaActual -= 8;
                if(casillaActual < 1) {
                    casillaActual = 1;
                }
                System.out.println("Liebre - Resbaló: " + casillaActual);
                
            } else {
                casillaActual += 3;
                System.out.println("Liebre - Avance lento: " + casillaActual);
            }

        } while (casillaActual < casillaFin);

        System.out.println("Liebre ha llegado a la meta!");

    }

    public void join() {
        try {
            this.hilo.join();
        } catch (InterruptedException e) {
            
            e.printStackTrace();
        }
    }

}
