package Servidor;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

import Modelo.EmpleadoDAO;
import Modelo.IEmpleadoDAO;
import Utils.Utilidades;

public class Servidor {

    public static void main(String[] args) {

        System.out.println("Servidor arrancado...");

        IEmpleadoDAO empleadoDAO = new EmpleadoDAO();

        ServerSocket servidor;
        try {
            servidor = new ServerSocket();

            // Dirección + puerto del servidor
            InetSocketAddress direccionServidor = new InetSocketAddress(Utilidades.DIRECCION, Utilidades.PUERTO);
        
            // Vinculamos el servidor a la dirección y puerto definidos
            servidor.bind(direccionServidor);

            // Bucle while para aceptar conexiones de clientes
            while (true) {
                // Por cada cliente obtenemos un socket para comunicarnos con él
                System.out.println("Esperando a que un cliente se conecte...");

                // El método accept() bloquea la ejecución del servidor hasta que un cliente se conecta
                // Cuando un cliente se conecta, accept() devuelve un socket para comunicarse con ese cliente
                Socket socketCliente = servidor.accept();
                System.out.println("Cliente conectado");

                // Para que se puedan ejecutar varias peticiones de clientes al mismo tiempo, creamos un nuevo hilo para cada cliente que se conecta
                // En este hilo se va a gestionar la comunicación con el cliente y la ejecución de su petición
                new ClienteHandler(socketCliente, empleadoDAO);
            }

        } catch (IOException e) {
            
            e.printStackTrace();

        }


    }

}
