package Ejercicio2;

public class Principal {
    
    public static void main(String[] args) {
        
        HiloFibonacci f4 = new HiloFibonacci(4);
        HiloFibonacci f7 = new HiloFibonacci(7);

        f4.start();
        f7.start();

    }

}
