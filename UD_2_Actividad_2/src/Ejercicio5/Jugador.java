package Ejercicio5;

public class Jugador extends Thread {

    private NumeroOculto numeroOculto;
    private int numeroJugador;

    // Constructor
    public Jugador(NumeroOculto numeroOculto, int numeroJugador) {
        this.numeroOculto = numeroOculto;
        this.numeroJugador = numeroJugador;
    }

    @Override
    public void run() {

        // Bucle hasta que finalice el juego
        while (!numeroOculto.isFinJuego()) {
            // Generamos número de forma aleatoria
            int numero = (int)(Math.random() * 20) + 1; // Número aleatorio entre 1 y 20
            // comprobarNumero se encarga de esperar si no es nuestro turno
            numeroOculto.comprobarNumero(numeroJugador, numero);
        }
    }

}
