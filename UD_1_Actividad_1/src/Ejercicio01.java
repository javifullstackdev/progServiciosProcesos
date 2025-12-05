import java.io.IOException;

public class Ejercicio01 {

    /*
     * Escribe un programa que se ejecute desde Windows que:
     * - Reciba como argumentos el comando y las opciones del comando que se quiere
     *  ejecutar. Si el programa no recibe ningún argumento, se mostrará un mensaje
     *  de error.
     * 
     *  - Cree un proceso hijo que ejecute el comando con las opciones
     *  correspondientes
     * 
     *  - Si la ejecución falla, debe mostrar un mensaje de error
     * 
     *  - El proceso padre debe esperar a que el hijo termine y mostrar:
     *   - El comando ejecutado
     *   - El código de finalización

     */

    public static void main(String[] args) {

        // Comprobamos la longitud de los argumentos
        if (args.length < 1) {
            System.out.println("ERROR. Debes pasarle al menos un argumento");
            System.exit(1);
            
        } else {
            // Creamos el proceso
            ProcessBuilder pB = new ProcessBuilder(args);

            try {
                // Iniciamos el proceso
                Process proceso = pB.start();

                // Esperamos a que termine
                int codigo = proceso.waitFor();

                System.out.println("Código de finalización: " + codigo);
                System.out.println("Comando ejecutado: " + pB.command());

            } catch (IOException e) {
                System.out.println("Error al ejecutar el proceso");
                e.printStackTrace();
                System.exit(2);
            } catch (InterruptedException e) {
                System.out.println("Proceso interrumpido");
                e.printStackTrace();
                System.exit(3);
            }
        }
    }
}