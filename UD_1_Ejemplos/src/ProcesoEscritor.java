/*
* Recibe un texto como argumento
* Lo guarda en un fichero de texto
*/

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class ProcesoEscritor {

    public static void main(String[] args) {
        
        // Comprobar que se recibe un argumento
        if(args.length != 1) {
            System.out.println("Error: no se ha recibido ningún argumento");
            // Generamos la salida del programa con un código de error
            System.exit(1);
        }

        try {
            String mensaje = args[0];
            PrintWriter pw = new PrintWriter(new FileWriter("datosEscritor.txt"));
            pw.println(mensaje);
            pw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
