package Ejercicio2;

public class PrincipalColecta {

    private static final int NUM_HILOS = 2;

    public static void main(String[] args) {

        Colecta colecta = new Colecta(2000);
        
        for(int i = 1; i <= NUM_HILOS; i++) {
            HiloConsumidor hiloC = new HiloConsumidor("Consumidor " + i, colecta);
            HiloRecolector hiloR = new HiloRecolector("Recolector " + i, colecta);
            hiloC.start();
            hiloR.start();
        }

    }

}
