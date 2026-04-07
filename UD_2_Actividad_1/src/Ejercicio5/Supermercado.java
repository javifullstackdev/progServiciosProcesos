package Ejercicio5;

public class Supermercado {

    public static void main(String[] args) {

        // Creamos los clientes
        Cliente c1 = new Cliente("Juan", new int[]{1, 2, 5, 4});
        int productos[] = {2, 3, 4, 5, 1};
        Cliente c2 = new Cliente("María", productos);

        Cajera cajera1 = new Cajera("Eva", c1);
        Cajera cajera2 = new Cajera("Lucía", c2);

        // Iniciamos los hilos
        cajera1.start();
        cajera2.start();

    }

}
