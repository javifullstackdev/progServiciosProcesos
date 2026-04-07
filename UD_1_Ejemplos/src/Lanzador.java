import java.io.IOException;
import java.io.InputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

public class Lanzador {

    public static void main(String[] args) {
        
        ProcessBuilder pbEscritor = new ProcessBuilder("java", "ProcesoEscritor", "Hola Mundo");

        pbEscritor.directory(new File("/bin"));

        try {
            Process escritor = pbEscritor.start();

            InputStream is = escritor.getInputStream();

            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            String linea;

            System.out.println("*** SALIDA ESTÁNDAR ***");

            while((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
            br.close();

            System.out.println("*** SALIDA DE ERROR ***");

            InputStream es = escritor.getErrorStream();

            BufferedReader brError = new BufferedReader(new InputStreamReader(es));

            String lineaError;

            while((lineaError = brError.readLine()) != null) {
                System.out.println(lineaError);
            }
            brError.close();

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

}
