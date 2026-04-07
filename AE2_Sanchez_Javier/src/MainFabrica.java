import Ejercicio2.Cliente;

public class MainFabrica {

    public static void main(String[] args) {

        // Primero, creamos los recursos compartidos:
        AlmacenTelas telas = new AlmacenTelas();
        AlmacenCamisetas camisetas = new AlmacenCamisetas();

        // Después, creamos y lanzamos los suminsitradores:
        new Suministrador("Suministrador 1", telas).start();
        new Suministrador("Suministrador 2", telas).start();

        // Creamos y lanzamos los costureros:
        new Costurero("Costurero 1", telas, camisetas).start();
        new Costurero("Costurero 2", telas, camisetas).start();

        // Creamos y lanzamos los clientes:
        new Cliente("Cliente 1", camisetas).start();
        new Cliente("Cliente 2", camisetas).start();

        System.out.println("--- Fábrica textil iniciada ---");
        
    }

}
