package Ejercicio2;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalDateTime;

/**
 * Servidor que escucha en el puerto 2000 y responde a las peticiones de los clientes.
 * @author Javier Sánchez
 * @version 1.0
 */

public class Servidor {

    /**
     * Método privado que genera la fecha actual en formato "dd/MM/yyyy".
     * @return
     */

    private static String generarFecha() {

        LocalDateTime actual = LocalDateTime.now();
        int dia = actual.getDayOfMonth();
        int mes = actual.getMonthValue();
        int anio = actual.getYear();

        String respuesta = String.format("Fecha actual: %02d/%02d/%04d", dia, mes, anio);


        return respuesta;
    }

    /**
     * Método privado que genera la hora actual en formato "HH:mm:ss".
     * @return
     */

    private static String generarHora() {

        LocalDateTime actual = LocalDateTime.now();
        int hora = actual.getHour();
        int minutos = actual.getMinute();
        int segundos = actual.getSecond();

        String respuesta = String.format("Hora actual: %02d:%02d:%02d", hora, minutos, segundos);

        return respuesta;
    }

    /**
     * Método principal que inicia el servidor y espera a que los clientes se conecten para responder a sus peticiones.
     * @param args
     */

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

            // Si es un "1" -> Hora
            if(texto.equals("1")) {
                salida.write(generarHora().getBytes());

            } else if(texto.equals("2")) {
                // Si es un "2" -> Fecha
                salida.write(generarFecha().getBytes());

            } else {
                salida.write("Petición incorrecta".getBytes());
            }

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
