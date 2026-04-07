package Ejemplo_TCP_Hilos;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        try {

            // Conectamos al servidor
            Socket socketCliente = new Socket();

            // Indicamos la dirección y puerto del servidor al que nos queremos conectar
            InetSocketAddress direccionServidor = new InetSocketAddress("localhost", 2000);

            int opcion;
            String peticion = "";
            
            // Nos conectamos al servidor
            socketCliente.connect(direccionServidor);
            
            System.out.println("Conexión establecida con el servidor");

            // Obtenemos los streams del socket para poder enviar y recibir información con el servidor
            ObjectOutputStream outOb = new ObjectOutputStream(socketCliente.getOutputStream());
            ObjectInputStream inOb = new ObjectInputStream(socketCliente.getInputStream());
            

            do { 
                // Menú
                System.out.println("--- MENÚ ---");
                System.out.println("1. Buscar persona por id");
                // Buscar persona por id
                System.out.println("2. Mostrar todas las personas");
                // Mostrar todas las personas
                System.out.println("3. Añadir persona");
                // Add, nombre, apellido, edad
                System.out.println("4. Eliminar persona");
                System.out.println("5. Mayores de edad");
                System.out.println("6. Salir");

                opcion = Integer.parseInt(scan.nextLine());

                switch(opcion) {

                    case 1: // Buscar persona por id
                        System.out.println("Id de la persona: ");
                        int id = Integer.parseInt(scan.nextLine());

                        // Enviamos al servidor el id de la persona que queremos consultar
                        outOb.writeObject("BUSCAR," + id);

                        // Respuesta del servidor con la persona encontrada o null si no existe
                        Persona persona = (Persona) inOb.readObject();

                        if(persona == null) {
                            System.out.println("No existe la persona con el id introducido");
                        } else {
                            System.out.println("Persona recibida del servidor: " + persona);
                        }
                        break;

                    case 2:
                        // Mostrar todas las personas
                        outOb.writeObject("MOSTRAR_TODOS");
                        // Recibimos la lista de personas del servidor y la mostramos
                        ArrayList<Persona> personas = (ArrayList<Persona>) inOb.readObject();
                        for(Persona p : personas) {
                            System.out.println(p);
                        }
                        break;

                    case 3:
                        // Añadir persona
                        System.out.println("Nombre: ");
                        String nombre = scan.nextLine();
                        System.out.println("Apellido: ");
                        String apellido = scan.nextLine();
                        System.out.println("Edad: ");
                        int edad = Integer.parseInt(scan.nextLine());
                        // Enviamos al servidor la nueva persona
                        outOb.writeObject("AÑADIR," + nombre + "," + apellido + "," + edad);
                        System.out.println(inOb.readObject());
                        break;

                    case 4:
                        // Eliminar persona
                        System.out.println("Id de la persona a eliminar: ");
                        int idEliminar = Integer.parseInt(scan.nextLine());
                        outOb.writeObject("ELIMINAR," + idEliminar);
                        System.out.println(inOb.readObject());
                        break;

                    case 5:
                        // Mayores de edad
                        outOb.writeObject("MAYORES_DE_EDAD");
                        ArrayList<Persona> mayores = (ArrayList<Persona>) inOb.readObject();
                        if(mayores.isEmpty()) {
                            System.out.println("No hay personas mayores de edad");
                        }
                        for (Persona p : mayores) {
                            System.out.println(p);
                        }
                        break;

                    case 6:
                        // Salir
                        System.out.println("Saliendo...");
                        break;


                    default:
                        System.out.println("Opción no válida");
                        break;

                }

            } while(opcion != 6);

            // Cerramos todo
            outOb.close();
            inOb.close();
            scan.close();
            socketCliente.close();


        } catch (IOException e) {
            
            e.printStackTrace();

        } catch (ClassNotFoundException e) {
            
            e.printStackTrace();

        }
    }

}
