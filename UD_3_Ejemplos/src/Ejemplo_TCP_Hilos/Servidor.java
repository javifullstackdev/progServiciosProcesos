package Ejemplo_TCP_Hilos;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {


    public static void main(String[] args) {

        try {
            // Creamos el objeto compartido de gestión de personas que se va a compartir entre los distintos hilos que se creen para atender a los clientes
            GestionPersonas personas = new GestionPersonas();

            // Creamos objeto para el servidor
            ServerSocket servidor;
            servidor = new ServerSocket();

            // Dirección + puerto del servidor
            InetSocketAddress direccionServidor = new InetSocketAddress("localhost", 2000);     
            
            // Vinculamos el servidor a la dirección y puerto definidos
            servidor.bind(direccionServidor);

            System.out.println("Servidor arrancado");

            // Bucle para aceptar peticiones simultáneas de clientes. 
            // Cada vez que un cliente se conecte, se creará un nuevo hilo para atenderlo y el servidor volverá a esperar a que se conecte otro cliente
            while(true) {
            
                // Esperamos a que un cliente se conecte
                Socket socketCliente = servidor.accept();

                System.out.println("Cliente conectado");

                // Para que se puedan ejecutar simultáneamente, creamos el hilo
                new HiloCliente(socketCliente, personas);

            }

        } catch (IOException e) {

            e.printStackTrace();

        }                

    }

}
