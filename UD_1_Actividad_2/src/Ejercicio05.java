import java.io.File;
import java.io.IOException;

public class Ejercicio05 {

    /*
     * Crea un programa Potencia.java que reciba dos argumentos enteros:
     * la base y el exponente, que clcule la potencia (base^exponente)
     * y muestre el resultado por pantalla
     * 
     * Crea un programa EjecutorPotencia.java que:
     * - Lance dos procesos hijos de Potencia
     * - La salida de dos procesos debe ser enviada a los archivos potencia1.txt y potencia2.txt
     *  y los errores a errorPotencia1.txt y errorPotencia2.txt
     */

    public static void main(String[] args) {
        
        ProcessBuilder pB1 = new ProcessBuilder("java", "Potencia", "4", "5");
        ProcessBuilder pB2 = new ProcessBuilder("java", "Potencia", "2", "3");

        try {

            // Redireccionamos la salida estándar y la salida de error

            pB1.redirectOutput(new File("potencia1.txt"));
            pB1.redirectError(new File("errorPotencia1.txt"));

            pB2.redirectOutput(new File("potencia2.txt"));
            pB2.redirectError(new File("errorPotencia2.txt"));

            // Establecemos directorio de trabajo
            pB1.directory(new File("bin"));
            pB2.directory(new File("bin"));

            Process proceso1 = pB1.start();
            Process proceso2 = pB2.start();

        } catch (IOException e) {

            e.printStackTrace();
        }
        

    }

}
