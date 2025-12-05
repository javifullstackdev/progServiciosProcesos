package Ejercicio2;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CalculadoraSubproceso {

    public static void main(String[] args) {

        // Validamos los argumos como siempre:
        
        if (args.length != 1) {
            System.err.println("Es necesario el nombre del fichero");
            System.exit(1);
        }

        String nombreFichero = args[0];
        int sumaTotal = 0;
        String linea;

        try (BufferedReader br = new BufferedReader(new FileReader(nombreFichero))) {
            
            while ((linea = br.readLine()) != null) {

                try {

                    int numero = Integer.parseInt(linea.trim());
                    sumaTotal += numero;

                } catch (NumberFormatException e) {

                    System.err.println("Error: se ha encontrado una línea no numérica");

                }
            }

            // Ahora imprimimos solamente el número:
            System.out.println(sumaTotal);

        } catch (IOException e) {

            System.err.println("Error al leer el archivo " + nombreFichero);
            System.exit(2);

        }

    }

}
