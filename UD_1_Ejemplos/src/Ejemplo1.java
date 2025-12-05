import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Ejemplo1 {

    public static void main(String[] args) {

        // /C ejecutamos y cerramos el símbolo del sistema
        // Si no lo quisiéramos cerrar, usamos /K
        
        ProcessBuilder pBuilder = new ProcessBuilder("cmd","/C","pong", "8.8.8.8");
        pBuilder.directory(new File("C:\\"));
        try {
            Process proceso = pBuilder.start();

            InputStream is = proceso.getInputStream();
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            System.out.println("*** SALIDA ESTÁNDAR ***");
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }

            InputStream iError = proceso.getErrorStream();
            BufferedReader brError = new BufferedReader(new InputStreamReader(iError));

            System.out.println("*** SALIDA DE ERROR ***");
            String lineaError;
            
            while((lineaError = brError.readLine()) != null) {
                System.out.println(lineaError);
            }

            proceso.waitFor();
            

        } catch (IOException | InterruptedException e) {
            
            e.printStackTrace();
        } 
    }

}
