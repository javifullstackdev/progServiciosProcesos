package Ejercicio2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.ArrayList;

public class Principal {

    public static void main(String[] args) {
        
        // Cantidad de números para cada proceso:
        int num1 = 10;
        int num2 = 20;

        int sumaTotalFinal = 0;

        List<Process> procesosGeneradores = new ArrayList<>();
        List<String> nombresArchivos = new ArrayList<>();

        String cp = "."; // Para el classpath

        
        // Vamos a lanzar 2 procesos GeneradorNumeros

        ProcessBuilder pB1 = new ProcessBuilder("java", "-cp", cp, "Ejercicio2.GeneradorNumeros", String.valueOf(1), String.valueOf(num1));
        ProcessBuilder pB2 = new ProcessBuilder("java", "-cp", cp, "Ejercicio2.GeneradorNumeros", String.valueOf(2), String.valueOf(num2));
        
        nombresArchivos.add("datos_1.txt");
        nombresArchivos.add("datos_2.txt");

        try {

            // Iniciamos los procesos:
            Process p1 = pB1.start();
            Process p2 = pB2.start();
            procesosGeneradores.add(p1);
            procesosGeneradores.add(p2);

            // Esperamos a que ambos procesos finalicen:
            for (int i = 0; i < procesosGeneradores.size(); i++) {

                Process p = procesosGeneradores.get(i);
                int codigo = p.waitFor();
                System.out.println("Generador " + (i + 1) + " terminado con código " + codigo);

            }

            // Lanzamos CalculadoraSubproceso:
            for (String archivo : nombresArchivos) {

                ProcessBuilder pBCalc = new ProcessBuilder("java", "-cp", cp, "Ejercicio2.CalculadoraSubproceso", archivo);
                Process pCalc = pBCalc.start();

                // Esperamos a que la calculadora termine:
                    pCalc.waitFor();

                try (BufferedReader reader = new BufferedReader(new InputStreamReader(pCalc.getInputStream()))){
                    String sumaStr = reader.readLine();


                    if (sumaStr != null) {

                        int sumaParcial = Integer.parseInt(sumaStr.trim());
                        sumaTotalFinal += sumaParcial;
                        System.out.println("Suma parcial de " + archivo + ": " + sumaParcial);

                    } else {

                        System.err.println("Error al realizar la suma del archivo " + archivo);
                    }

                }

            }

            // Mostramos la suma total final por consola:

            System.out.println("\n--- RESULTADO FINAL ---");
            System.out.println("Suma total de los experimentos: " + sumaTotalFinal);

        } catch (IOException e) {

            System.err.println("Error al lanzar el proceso");
            e.printStackTrace();

        } catch (InterruptedException e) {

            System.err.println("Un proceso ha sido interrumpido");
            e.printStackTrace();
        }

    }

}
