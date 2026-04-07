package Ejercicio4;

public class Carrera {

    public static String ganador = null;

    public static void main(String[] args) throws InterruptedException {

        int casillaFin = 20;

        HiloTortuga t = new HiloTortuga(casillaFin);
        t.start();

        HiloLiebre l = new HiloLiebre(casillaFin);

        t.join();
        l.join();

        System.out.println("** FIN DE LA CARRERA **");

        System.out.println("El ganador es: " + ganador);

    }

}
