package Ejercicio2;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

public class GeneradorNumeros {

    public static void main(String[] args) {
        
        // Realizamos validación de seguridad: esperamos un ID y CANTIDAD
        if (args.length != 2) {
            System.err.println("Se necesitan dos argumentos: <id> y <cantidad>");
            System.exit(1);
        }

        int idProceso = 0;
        int cantidad = 0;

        try {

            idProceso = Integer.parseInt(args[0]);
            cantidad = Integer.parseInt(args[1]);

        } catch (NumberFormatException e) {

            System.err.println ("Los argumentos deben ser números enteros");
            System.exit(2);

        }

        String nombreFichero = "datos_" + idProceso + ".txt";

        // Utilizamos la clase Random para generar números aleatorios:
        Random random = new Random();

        try (PrintWriter pw = new PrintWriter(new FileWriter(nombreFichero))) {

            for (int i = 0; i < cantidad; i++) {
                // Generamos un número entre 0 y 99
                int numero = random.nextInt(100) + 1;
                pw.println(numero);
            }

        } catch (IOException e) {

            System.err.println("Error al escribir el archivo " + nombreFichero);
            e.printStackTrace();
            System.exit(3);

        }

    }

}
