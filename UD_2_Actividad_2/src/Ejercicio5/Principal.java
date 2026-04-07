package Ejercicio5;

public class Principal {

    public static void main(String[] args) {

        final int numeroJugadores = 3;
        
        NumeroOculto numeroOculto = new NumeroOculto(numeroJugadores);

        Thread[] jugadores = new Thread[numeroJugadores];

        for(int i = 1; i <= numeroJugadores; i++) {
            Jugador j = new Jugador(numeroOculto, i);
            j.start();
            jugadores[i - 1] = j;
            

        }

        // Esperamos a que todos los hilos terminen
        for(Thread h : jugadores) {
            try {
                h.join();
            } catch (InterruptedException e) {
                System.out.println("Hilo interrumpido: " + e.getMessage());
                e.printStackTrace();
            }
        }

        System.out.println("Partida finalizada");

    }

}
