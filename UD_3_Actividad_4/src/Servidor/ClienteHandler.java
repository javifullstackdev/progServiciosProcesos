package Servidor;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import Modelo.Empleado;
import Modelo.IEmpleadoDAO;

public class ClienteHandler extends Thread{

    private Socket socketCliente;
    private IEmpleadoDAO empleadoDAO;

    public ClienteHandler(Socket socketCliente, IEmpleadoDAO empleadoDAO) {
        super();
        this.socketCliente = socketCliente;
        this.empleadoDAO = empleadoDAO;
        this.start();
    }

    @Override
    public void run() {

        try {

            // Obtener stream de entrada y salida del socketCliente para comunicarnos con el cliente
            ObjectOutputStream out = new ObjectOutputStream(socketCliente.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socketCliente.getInputStream());
            boolean conectado = true;

            while(conectado) {

                // 1. Recibimos del cliente el número de petición que quiere ejecutar
                int opcion = in.readInt();
                System.out.println("Petición recibida: " + opcion);

                // 2. Dependiendo de la petición, se realiza una acción u otra utilizando el empleadoDAO para acceder a la base de datos
                switch(opcion) {

                    case 1:
                        // Listar todos los empleados
                        out.writeObject(empleadoDAO.obtenerTodos());
                        // Forzamos a enviar la respuesta al cliente llamando a flush() después de escribir en el stream
                        out.flush();
                        break;

                    case 2:
                        // Buscar un empleado por su ID
                        // Leemos el ID del empleado que nos envía el cliente
                        int idEmpleado = in.readInt();
                        out.writeObject(empleadoDAO.obtenerPorId(idEmpleado));
                        // Forzamos a enviar la respuesta al cliente llamando a flush() después de escribir en el stream
                        out.flush();
                        break;

                    case 3:
                        // Buscar empleados por departamento
                        // Leemos el nombre del departamento que nos envía el cliente
                        String departamento = in.readUTF();
                        out.writeObject(empleadoDAO.obtenerPorDepartamento(departamento));
                        // Forzamos a enviar la respuesta al cliente llamando a flush() después de escribir en el stream
                        out.flush();
                        break;

                    case 4:
                        // Insertar un nuevo empleado
                        // Leemos los datos del nuevo empleado que nos envía el cliente
                        Empleado e = (Empleado) in.readObject();
                        // Realiza consulta a la base de datos
                        out.writeBoolean(empleadoDAO.insertarEmpleado(e));
                        // Forzamos a enviar la respuesta al cliente llamando a flush() después de escribir en el stream
                        out.flush();
                        break;

                    case 5:
                        // Eliminar un empleado
                        int idDelete = in.readInt();
                        System.out.println("ID del empleado a eliminar: " + idDelete);
                        out.writeBoolean(empleadoDAO.eliminarEmpleado(idDelete));
                        // Forzamos a enviar la respuesta al cliente llamando a flush() después de escribir en el stream
                        out.flush();
                        break;

                    case 6:
                        // Salir
                        System.out.println("El cliente ha cerrado la conexión");
                        out.close();
                        in.close();
                        socketCliente.close();
                        conectado = false;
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
