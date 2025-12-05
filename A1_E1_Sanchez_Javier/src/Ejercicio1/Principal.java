package Ejercicio1;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Principal {

    public static void main(String[] args) {

        // Comprobamos los argumentos:
        if (args.length < 1) {
            System.out.println("Error: debes pasar al menos el número de procesos");
            System.exit(1);
        }

        int numProcesos = 0;
        try {
            numProcesos = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Error: el primer argumento debe ser un entero");
            System.exit(1);
        }

        if (args.length != numProcesos + 1) {
            System.out.println("Error: la cantidad de argumentos no coincide con el número de procesos");
            System.exit(1);
        }

        // Almacenamos los procesos en una lista:
        List<Process> procesos = new ArrayList<>();
        List<String> nombresArchivos = new ArrayList<>();

        // Creamos y lanzamos los procesos:

        for (int i = 1; i <= numProcesos; i++) {
            String idProceso = String.valueOf(i);
            String numExp = args[i];

            // Usamos ProcessBuilder:
            ProcessBuilder pB = new ProcessBuilder("java", "-cp", ".", "Ejercicio1.GeneradorExperimentos", idProceso, numExp);
            try {
                // Lanzamos el proceso:
                Process proceso = pB.start();
                procesos.add(proceso);
                nombresArchivos.add("experimentos_proceso_" + idProceso + ".txt");

                // Podemos imprimir el PID de cada proceso:
                System.out.println("Proceso " + idProceso + " (PID: " + proceso.pid() + ") lanzado");

            } catch (IOException e) {
                System.out.println("Error al lanzar el proceso " + idProceso);
                e.printStackTrace();
                System.exit(2);
            }
        }

        // Esperamos a que terminen los procesos hijos:
        for (int i = 0; i < procesos.size(); i++) {
            Process p = procesos.get(i);
            try {
                // Esperamos la finalización:
                int codigo = p.waitFor();
                System.out.println("Proceso " + (i + 1) + " terminado con código " + codigo);
            } catch (InterruptedException e) {
                System.out.println("El proceso " + (i + 1) + " fue interrumpido");
                System.exit(3);
            }
        }

        // Leemos y mostramos los resultados:
        for (int i = 0; i < nombresArchivos.size(); i++) {
            String nombreArchivo = nombresArchivos.get(i);
            System.out.println("\n--- Resultados del PROCESO " + (i + 1) + " ---");

            try (BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo))) {
                String linea;
                // Leemos línea a línea hasta que no haya más:
                while ((linea = reader.readLine()) != null) {
                    System.out.println(linea);
                }
            } catch (FileNotFoundException e) {
                System.err.println("Error: archivo " + nombreArchivo + " no encontrado");
            } catch (IOException e) {
                System.err.println("Error al leer el archivo " + nombreArchivo);
                e.printStackTrace();
            }

        }

    }
    
}
