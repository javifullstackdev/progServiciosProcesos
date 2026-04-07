import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.SocketException;
import java.time.LocalDateTime;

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

    public static void main(String[] args) {

        try {

            // Creamos la dirección del servidor
            InetSocketAddress direccionServidor = new InetSocketAddress("localhost", 2000);

            // Creamos el DatagramSocket para el servidor
            DatagramSocket datagramSocket = new DatagramSocket(direccionServidor);

            // 2º Recibimos datagramas del cliente

            // Creamos datagrama donde recibimos la petición del cliente, con un buffer de 100 bytes
            byte[] mensajeRecibido = new byte[100];
            DatagramPacket recibidoDatagramPacket = new DatagramPacket(mensajeRecibido, 100);

            // El servidor se queda a la espera de recibir un datagrama del cliente
            datagramSocket.receive(recibidoDatagramPacket);

            // Dependiente del mensaje recibido, generamos la respuesta correspondiente
            String textoRecibido = new String(mensajeRecibido).trim();

            // Tenemos que crear el datagrama que se va a enviar al cliente

            // 3º Enviamos datagramas de respuesta al cliente
            
            if (textoRecibido.equals("1")) {

                String respuesta = generarHora();
                DatagramPacket enviado = new DatagramPacket(respuesta.getBytes(), respuesta.length(), recibidoDatagramPacket.getAddress(), recibidoDatagramPacket.getPort());
                datagramSocket.send(enviado);

            } else if (textoRecibido.equals("2")) {

                String respuesta = generarFecha();
                DatagramPacket enviado = new DatagramPacket(respuesta.getBytes(), respuesta.length(), recibidoDatagramPacket.getAddress(), recibidoDatagramPacket.getPort());
                datagramSocket.send(enviado);
                
            } else {

                String respuesta = "Petición incorrecta";
                DatagramPacket enviado = new DatagramPacket(respuesta.getBytes(), respuesta.length(), recibidoDatagramPacket.getAddress(), recibidoDatagramPacket.getPort());
                datagramSocket.send(enviado);
                
            }

            // Cerramos todo
            datagramSocket.close();


        } catch (SocketException e) {

            e.printStackTrace();

        } catch (Exception e) {

            e.printStackTrace();
        }   

    }

}
