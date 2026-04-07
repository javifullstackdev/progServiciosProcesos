package Ejercicio5;

public class NumeroOculto {

    private int numeroJugadores;
    private int turno;
    private int numeroOculto;
    private boolean finJuego;
    private int jugadorGanador;

    // Constructor
    public NumeroOculto(int numeroJugadores) {
        this.numeroJugadores = numeroJugadores;
        this.turno = 1;
        this.numeroOculto = (int)(Math.random() * 20) + 1; // Número aleatorio entre 1 y 20
        System.out.println("Número oculto: " + this.numeroOculto);
        this.finJuego = false;
    }

    // Métodos
    public synchronized int getTurno() {
        return this.turno;
    }

    public synchronized boolean isFinJuego() {
        return this.finJuego;
    }

    public synchronized void comprobarNumero(int jugador, int numeroJugador) {

        // Esperamos hasta que sea nuestro turno o termine el juego
        while (jugador != this.turno && !this.finJuego) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println("Hilo interrumpido: " + e.getMessage());
                Thread.currentThread().interrupt();
                return;
            }
        }

        // Si el juego ya terminó mientras esperábamos, salimos
        if (this.finJuego) return;

        // Es nuestro turno: comprobamos el número
        System.out.println("Jugador " + jugador + " su número es: " + numeroJugador);

        if (numeroJugador == this.numeroOculto) {
            System.out.println("Jugador " + jugador + " ha acertado el número oculto: " + numeroJugador);
            this.finJuego = true;
            notifyAll();
        } else {
            System.out.println("Jugador " + jugador + " no ha acertado el número oculto: " + numeroJugador);
            // Pasamos el turno al siguiente jugador
            this.turno++;
            if (this.turno > this.numeroJugadores) {
                this.turno = 1;
            }
            notifyAll();
        }

    }

}
