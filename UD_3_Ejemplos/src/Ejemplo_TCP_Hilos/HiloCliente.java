package Ejemplo_TCP_Hilos;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class HiloCliente extends Thread {

    private Socket socketCliente;
    private GestionPersonas personas;

    public HiloCliente(Socket socketCliente, GestionPersonas personas) {

        this.socketCliente = socketCliente;
        this.personas = personas;
        this.start();  // Iniciamos el hilo
    }

    @Override
    public void run() {

        // Lógica del programa

        try {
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
                    outOb.writeObject(personas.getPersona(id));

                } else if (partes[0].equals("MOSTRAR_TODOS")) {
                    outOb.writeObject(personas.getTodos());

                } else if (partes[0].equals("AÑADIR")) {
                    String nombre = partes[1];
                    String apellido = partes[2];
                    int edad = Integer.parseInt(partes[3]);
                    personas.addPersona(nombre, apellido, edad);
                    outOb.writeObject("Persona añadida correctamente");

                } else if (partes[0].equals("ELIMINAR")) {
                    int idEliminar = Integer.parseInt(partes[1]);

                    if(personas.eliminarPersona(idEliminar)) {
                        outOb.writeObject("Persona eliminada correctamente");
                    } else {
                        outOb.writeObject("No se ha encontrado la persona con id " + idEliminar);
                    }

                }else if (partes[0].equals("MAYORES_DE_EDAD")) {
                    
                    if(personas.mayoresEdad().isEmpty()) {
                        outOb.writeObject("No hay personas mayores de edad");
                    } else {
                        outOb.writeObject(personas.mayoresEdad());
                    }
                
                }else if (partes[0].equals("SALIR")) {
                    break;
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
