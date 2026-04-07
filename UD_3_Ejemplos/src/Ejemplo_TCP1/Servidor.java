package Ejemplo_TCP1;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

    public static void main(String[] args) {

        try {
            // Creamos objeto ServerSocket para el servidor
            ServerSocket servidor = new ServerSocket();
            // Definimos la dirección y el puerto del socket del servidor
            InetSocketAddress direccion = new InetSocketAddress("localhost", 2000);
            // Vinculamos el socket del servidor a la dirección y puerto definidos
            servidor.bind(direccion);
            
            System.out.println("Servidor arrancado");
            

            Socket socketCliente = servidor.accept(); // Esperamos a que un cliente se conecte
            System.out.println("Cliente conectado");

            // Obtenemos los streams del socket para poder enviar y recibir información con el cliente
            InputStream entrada = socketCliente.getInputStream();
            OutputStream salida = socketCliente.getOutputStream();

            // Leemos la petición del cliente (en este caso, una frase)
            // Declaramos una variable donde guardamos el mensaje del cliente
            byte[] mensaje = new byte[100];

            // Leemos el mensaje del cliente y lo guardamos en la variable mensaje
            entrada.read(mensaje); 

            // Traducimos los bytes del mensaje a un String para poder mostrarlo por pantalla
            String texto = new String(mensaje).trim();
            System.out.println("Mensaje recibido del cliente: " + texto);

            // Enviamos una respuesta al cliente
            String respuesta = "Tamaño del mensaje recibido: " + texto.length();
            salida.write(respuesta.getBytes());

            // Cuando terminamos la comunicación, cerramos todo
            salida.close();
            entrada.close();
            socketCliente.close();
            servidor.close();

        } catch (Exception e) {
            System.out.println("Error al iniciar el servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
