package Ejercicio2;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        try {
            
            Socket socket = new Socket();
            InetSocketAddress direccion = new InetSocketAddress("localhost", 2000);
            socket.connect(direccion);

            System.out.println("Conexión establecida con el servidor");

            // Obtenemos los streams del socket para poder enviar y recibir información con el servidor
            InputStream entradaServidor = socket.getInputStream();
            OutputStream salidaServidor = socket.getOutputStream();

            String peticion ="";

            System.out.println("Introduce una petición (1 para hora, 2 para fecha): ");

            peticion = entrada.nextLine();

            // Enviamos la petición al servidor
            salidaServidor.write(peticion.getBytes());

            // Declaramos la variable donde guardaremos la respuesta del servidor
            byte[] respuesta = new byte[100];

            // Leemos la respuesta del servidor y la guardamos en la variable respuesta
            entradaServidor.read(respuesta);

            // Mostramos la respuesta del servidor por pantalla
            System.out.println("Respuesta del servidor: " + new String(respuesta).trim());

            // Cerramos todo
            salidaServidor.close();
            entradaServidor.close();
            socket.close();
            entrada.close();

        } catch (IOException e) {

            e.printStackTrace();

        }

    }

}
