package Ejercicio1;
import java.io.FileWriter;
import java.io.IOException;

public class GeneradorExperimentos {

    public static void main(String[] args) {
        
        // Comprobamos el número de argumentos (necesitamos 2: el id del proceso y la cantidad de experimentos en cada uno)
        if (args.length != 2) {
            System.out.println("Se necesitan dos argumentos: <id_proceso> y <cantidad_experimentos>");
            System.exit(1);
        }

        // Si hay dos o más argumentos, seguimos:
        int idProceso = 0;
        int numExperimentos = 0;

        try {

            idProceso = Integer.parseInt(args[0]);
            numExperimentos = Integer.parseInt(args[1]);

        } catch (NumberFormatException e) {  // Al intentar utilizar IOException me daba error

            System.err.println("Los argumentos deben ser números enteros");
            e.printStackTrace();
            System.exit(2);

        }

        // Una vez que tenemos los argumentos, definimos el nombre del fichero:
        String nombreFichero = "experimentos_proceso_" + idProceso + ".txt";

        // Escribimos en el fichero:
        try (FileWriter fw = new FileWriter(nombreFichero)) {

            // Utilizamos un bucle for para dar nombre a cada experimento:
            for (int i = 1; i <= numExperimentos; i++) {
                String experimento = "Experimento-" + i;
                fw.write(experimento + "\n");
            }

            // Salida estándar:
            System.out.println("Proceso " + idProceso + " ha generado " + numExperimentos + " experimentos en" + nombreFichero);

        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo: " + nombreFichero);
            e.printStackTrace();
            System.exit(2);
        }
    }
}
