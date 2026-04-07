import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Servidor {

    private static ArrayList<Persona> personas = new ArrayList<Persona>();

    private static void cargaInicial() {

        personas.add(new Persona("Javier", "Sánchez", 35));
        personas.add(new Persona("Iván", "Monge", 39));
        personas.add(new Persona("Pedro", "López", 40));
    }

    private synchronized static Persona getPersona(int id) {

        for ( Persona p : personas) {
            if (p.getId() == id) {
                return p;
            }
        }

        return null;
    }

    private synchronized static boolean eliminarPersona(int id) {

        return personas.removeIf(p -> p.getId() == id);
    }

    private synchronized static ArrayList<Persona> mayoresEdad() {
        ArrayList<Persona> mayoresEdad = new ArrayList<>();

        for (Persona p : personas) {
            if (p.getEdad() >= 18) {
                mayoresEdad.add(p);
            }
        }

        return mayoresEdad;
    }

    public static void main(String[] args) {

        cargaInicial();

        try {
            // Creamos objeto para el servidor
            ServerSocket servidor;

            servidor = new ServerSocket();

            // Dirección + puerto del servidor
            InetSocketAddress direccionServidor = new InetSocketAddress("localhost", 2000);     
            
            // Vinculamos el servidor a la dirección y puerto definidos
            servidor.bind(direccionServidor);

            System.out.println("Servidor arrancado");
            
            // Esperamos a que un cliente se conecte
            Socket socketCliente = servidor.accept();

            System.out.println("Cliente conectado");

            // Creamos un flujo de entrada para recibir el mensaje del cliente y un flujo de salida para enviar la respuesta
            ObjectInputStream inOb = new ObjectInputStream(socketCliente.getInputStream());
            ObjectOutputStream outOb = new ObjectOutputStream(socketCliente.getOutputStream());

            while(true) {
                // Esperamos a recibir una petición del cliente
                
                // La petición la recibimos en formato texto
                String peticion = (String) inOb.readObject();

                String partes[] = peticion.split(",");

                if (partes[0].equals("BUSCAR")) {
                    int id = Integer.parseInt(partes[1]);
                    outOb.writeObject(getPersona(id));

                } else if (partes[0].equals("MOSTRAR_TODOS")) {
                    outOb.writeObject(new ArrayList<>(personas));

                } else if (partes[0].equals("AÑADIR")) {
                    String nombre = partes[1];
                    String apellido = partes[2];
                    int edad = Integer.parseInt(partes[3]);
                    personas.add(new Persona(nombre, apellido, edad));
                    outOb.writeObject("Persona añadida correctamente");

                } else if (partes[0].equals("ELIMINAR")) {
                    int idEliminar = Integer.parseInt(partes[1]);

                    if(eliminarPersona(idEliminar)) {
                        outOb.writeObject("Persona eliminada correctamente");
                    } else {
                        outOb.writeObject("No se ha encontrado la persona con id " + idEliminar);
                    }

                }else if (partes[0].equals("MAYORES_DE_EDAD")) {
                    
                    if(mayoresEdad().isEmpty()) {
                        outOb.writeObject("No hay personas mayores de edad");
                    } else {
                        outOb.writeObject(mayoresEdad());
                    }
                
                }else if (partes[0].equals("SALIR")) {
                    break;
                }
            }

        } catch (IOException e) {

            e.printStackTrace();

        } catch (ClassNotFoundException e) {

            e.printStackTrace();
        }


    }

}
