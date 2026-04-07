package Cliente;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.List;

import Modelo.Empleado;
import Utils.Utilidades;

public class Cliente {

    // Modularizamos el código del menú en un método para que el main() esté más limpio y sea más fácil de leer

    public static void mostrarMenu() {
        System.out.println("1. Listar todos los empleados");
        System.out.println("2. Buscar un empleado por su ID");
        System.out.println("3. Buscar empleados por departamento");
        System.out.println("4. Insertar un nuevo empleado");
        System.out.println("5. Eliminar un empleado");
        System.out.println("6. Salir");
    }

    public static void main(String[] args) {

        // Nos conectamos al servidor
        // Creamos el socket del cliente y lo conectamos a la dirección y puerto del servidor
        Socket socketCliente = new Socket();
        InetSocketAddress direccionServidor = new InetSocketAddress(Utilidades.DIRECCION, Utilidades.PUERTO);
        int opcion = 0;

        try {

            socketCliente.connect(direccionServidor);
            System.out.println("Conectado al servidor");

            Utilidades utils = new Utilidades();

            // Obtener streams de entrada y salida para comunicarse con el servidor
            ObjectOutputStream out = new ObjectOutputStream(socketCliente.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socketCliente.getInputStream());

            do {

                mostrarMenu();
                opcion = utils.leerEnteroRango("Introduce una opción [1-6]: ", 1, 6);

                // Enviar petición al servidor utilizando el stream de salida
                out.writeInt(opcion); // En este caso, la petición es listar todos los empleados, que corresponde a la opción 1 del menú del servidor
                out.flush(); // Es importante llamar a flush() después de escribir en el stream para asegurarnos de que los datos se envían al servidor
                
                // Dependiente de la opción que pongamos, el servidor nos va a enviar un tipo de dato u otro, por lo que tenemos que leer la respuesta del servidor utilizando el stream de entrada y hacer un cast al tipo de dato que esperamos recibir
                switch (opcion) {

                    case 1:
                        // Listar todos los empleados
                        List<Empleado> empleados = (List<Empleado>) in.readObject();
                        
                        // Mostrar los empleados recibidos del servidor
                        utils.mostrarListaEmpleados(empleados);
                        break;

                    case 2:
                        // Buscar un empleado por su ID
                        // Pedimos al usuario el ID del empleado que quiere buscar
                        int idEmpleado = utils.leerEntero("Introduce el ID del empleado a buscar: ");

                        // Enviamos el ID del empleado al servidor para que lo busque en la base de datos
                        out.writeInt(idEmpleado);
                        // Forzamos el envío de los datos al servidor
                        out.flush();
                        // Leemos la respuesta del servidor, que en este caso va a ser un objeto Empleado con los datos del empleado que hemos buscado  
                        Empleado e = (Empleado)in.readObject();

                        // Comprobamos qu el servidor nos devuelve un empleado (si el empleado no existe, el servidor nos devuelve null)
                        if (e != null) {
                            System.out.println("Empleado encontrado: " + e);
                        } else {
                            System.out.println("Empleado no encontrado");
                        }
                        break;

                    case 3:
                        // Buscar empleados por departamento
                        // Pedimos al usuario el nombre del departamento del que quiere buscar empleados
                        String departamento = utils.leerTexto("Introduce el nombre del departamento: ");

                        // Enviamos el nombre del departamento al servidor para que busque en la base de datos los empleados que pertenecen a ese departamento
                        out.writeUTF(departamento);
                        // Forzamos el envío de los datos al servidor
                        out.flush();

                        // Leemos la respuesta del servidor, que en este caso va a ser una lista de empleados que pertenecen al departamento que hemos buscado
                        List<Empleado> empleadosDepartamento = (List<Empleado>) in.readObject();

                        // Mostramos la lista de empleados del departamento recibido del servidor
                        utils.mostrarListaEmpleados(empleadosDepartamento);

                        break;

                    case 4:
                        // Insertar un nuevo empleado
                        String nombre = utils.leerTexto("Introduce el nombre del nuevo empleado: ");
                        String apellido = utils.leerTexto("Introduce el apellido del nuevo empleado: ");
                        String dep = utils.leerTexto("Introduce el departamento del nuevo empleado: ");
                        String puesto = utils.leerTexto("Introduce el puesto del nuevo empleado: ");
                        double salario = utils.leerDouble("Introduce el salario del nuevo empleado: ");
                        
                        // Creamos el objeto Empleado con los datos del nuevo empleado
                        Empleado nuevoEmpleado = new Empleado(nombre, apellido, dep, puesto, salario);
                        
                        // Enviamos el objeto empleado con los datos del nuevo empleado al servidor para que lo inserte en la base de datos
                        out.writeObject(nuevoEmpleado);
                        // Forzamos el envío de los datos al servidor
                        out.flush();

                        // Recibimos la respuesta del servidor, que en este caso va a ser un booleano indicando si se ha insertado el empleado correctamente o no
                        if(in.readBoolean()) {
                            System.out.println("Empleado insertado correctamente");
                        } else {
                            System.out.println("No se pudo insertar el empleado");

                        }
                        break;

                    case 5: 
                        // Eliminar un empleado
                        int idDelete = utils.leerEntero("Introduce el ID del empleado a eliminar: ");
                        out.writeInt(idDelete);
                        // Forzamos el envío de los datos al servidor
                        out.flush();
                        // Leemos la respuesta del servidor, que en este caso va a ser un booleano indicando si se ha eliminado el empleado correctamente
                        if (in.readBoolean()) {
                            System.out.println("Empleado eliminado correctamente");
                        } else {
                            System.out.println("No se pudo eliminar el empleado");
                        }

                        break;

                    case 6:
                        System.out.println("Saliendo...");
                        break;
                
                    default:
                        System.out.println("Opción no válida");
                        break;
                }


            } while (opcion != 6); // La opción 6 es salir

        } catch (IOException | ClassNotFoundException e) {

            e.printStackTrace();

        }

    }

}
