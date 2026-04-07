import java.io.File;
import java.io.IOException;

public class Ejercicio02 {

    /*
     * Escribe un programa que se ejecute desde Linux que:
     * Establezca el directorio de trabajo de ProcessBuilder
     * Recupere y muestre la ruta del directorio de trabajo
     * Cree un proceso y muestre su PID
     * Detenga la ejecución del proceso durante 2 segundos
     * (Puedes utilizar Thread.sleep (int tiempo ms))
     * Compruebe si el proceso está vivo con el método isAlive()
     * Si está vivo, lo finalizará y se mostrará el mensaje:
     * "Terminamos el proceso de forma manual"
     * Si ya ha finalizado, mostrará el mensaje "El proceso ha finalizado"
     */

    public static void main(String[] args) {

        ProcessBuilder pB = new ProcessBuilder("calc");

        // Establecemos el directorio
        pB.directory(new File("C:\\"));
        
        try {

            Process proceso = pB.start();

            File file = pB.directory();

            System.out.println("RUTA ABSOLUTA: " + file.getAbsolutePath());

            System.out.println("PID: " + proceso.pid());

            // Detenemos la ejecución durante 2s
            Thread.sleep(2000);

            if (proceso.isAlive()) {
                System.out.println("Terminamos el proceso de forma manual");

                // Finalizamos el proceso
                proceso.destroy();
            } else {
                System.out.println("El proceso ha finalizado");
            }
            
        } catch (IOException e) {
            System.out.println("Error al iniciar el proceso");
            e.printStackTrace();

        } catch (InterruptedException e) {
            System.out.println("Error al detener el proceso");
            e.printStackTrace();
        }
    }
}