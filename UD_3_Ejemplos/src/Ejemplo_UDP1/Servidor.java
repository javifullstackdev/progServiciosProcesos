package Ejemplo_UDP1;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;

public class Servidor {

    public static void main(String[] args) {


        try {

            InetSocketAddress direccionServidor = new InetSocketAddress("localhost", 2000);
            DatagramSocket datagramSocket = new DatagramSocket(direccionServidor);
                
            // Recibimos datagrama
            byte[] mensajeRecibido = new byte[100];
            DatagramPacket datagramaRecibido = new DatagramPacket(mensajeRecibido, 100);
            datagramSocket.receive(datagramaRecibido);
            String textoRecibido = new String(mensajeRecibido).trim();
            System.out.println("Texto recibido: " + textoRecibido);

            // Para enviar respuesta al cliente, necesitamos su dirección y puerto
            InetAddress direccionCliente = datagramaRecibido.getAddress(); // Dirección del cliente
            int puertoCliente = datagramaRecibido.getPort(); // Puerto del cliente

            // Enviamos datagrama
            String textoEnviar = "Tamaño:" + textoRecibido.length();
            System.out.println("Texto recibido: " + textoRecibido);
            DatagramPacket datagramaEnviar = new DatagramPacket(textoEnviar.getBytes(), textoEnviar.length(), direccionCliente, puertoCliente);
            datagramSocket.send(datagramaEnviar);

            datagramSocket.close();


        } catch (IOException e) {

            System.out.println("Error al iniciar el servidor");
            e.printStackTrace();

        }

    }

}
