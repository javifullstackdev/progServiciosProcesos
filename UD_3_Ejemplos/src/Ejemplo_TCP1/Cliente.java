package Ejemplo_TCP1;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {


        try {

            Scanner scan = new Scanner(System.in);

            // Creamos un socket para conectarnos al servidor
            Socket cliente = new Socket();
            // Definimos la dirección y el puerto del servidor al que nos queremos conectar
            InetSocketAddress direccionServidor = new InetSocketAddress("localhost", 2000);

            cliente.connect(direccionServidor);
            System.out.println("Conectados al servidor");

            // Obtenemos los streams del socket para poder enviar y recibir información con el servidor
            InputStream entrada = cliente.getInputStream();
            OutputStream salida = cliente.getOutputStream();

            System.out.println("Dime una frase");
            String text = scan.nextLine();

            // Enviamos la frase al servidor en el formato correcto (bytes)
            salida.write(text.getBytes()); 

            // Recibimos la respuesta del servidor
            byte[] respuesta = new byte[100];
            entrada.read(respuesta);

            System.out.println(new String(respuesta).trim());

            // Cuando terminamos la comunicación, cerramos todo
            salida.close();
            entrada.close();
            cliente.close();

            
            
        } catch (Exception e) {
            System.out.println("Error al conectar con el servidor: " + e.getMessage());
            e.printStackTrace();
        }
        

    }

}
