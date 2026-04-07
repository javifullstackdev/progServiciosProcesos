import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        try {

            // Creamos el datagramSocket para el cliente
            DatagramSocket datagramSocket = new DatagramSocket();
            InetAddress destino = InetAddress.getByName("localhost");

            System.out.println("Introduce una petición (1 para hora, 2 para fecha): ");
            String peticion = scan.nextLine();

            // Creamos el datagrama con la petición del cliente, indicando el destino y el puerto del servidor
            DatagramPacket datagramPacketEnviado = new DatagramPacket(peticion.getBytes(), peticion.length(), destino, 2000);

            // Envaimos el datagrama al servidor
            datagramSocket.send(datagramPacketEnviado);

            // Recibimos datagrama del servidor
            byte[] mensaje = new byte[100];
            DatagramPacket datagramPacketRecibido = new DatagramPacket(mensaje, 100);
            datagramSocket.receive(datagramPacketRecibido);

            System.out.println(new String(mensaje).trim());

            // Cerramos todo
            datagramSocket.close();
            scan.close();

            
        } catch (Exception e) {
            
            e.printStackTrace();

        }

        

    }

}
