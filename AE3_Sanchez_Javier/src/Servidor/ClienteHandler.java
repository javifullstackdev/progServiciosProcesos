package Servidor;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import Modelo.IProductoDAO;
import Modelo.Producto;


public class ClienteHandler extends Thread{

    private Socket socketCliente;
    private IProductoDAO productoDAO;

    public ClienteHandler(Socket socketCliente, IProductoDAO productoDAO) {
        super();
        this.socketCliente = socketCliente;
        this.productoDAO = productoDAO;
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

                // 2. Dependiendo de la petición, se realiza una acción u otra utilizando el productoDAO para acceder a la base de datos
                switch(opcion) {

                    case 1:
                        // Listar todos los productos
                        out.writeObject(productoDAO.obtenerTodos());
                        // Forzamos a enviar la respuesta al cliente llamando a flush() después de escribir en el stream
                        out.flush();
                        break;

                    case 2:
                        // Buscar un producto por su ID
                        // Leemos el ID del producto que nos envía el cliente
                        int idProducto = in.readInt();
                        out.writeObject(productoDAO.obtenerPorId(idProducto));
                        // Forzamos a enviar la respuesta al cliente llamando a flush() después de escribir en el stream
                        out.flush();
                        break;

                    case 3:
                        // Buscar productos por categoría
                        // Leemos el nombre de la categoría que nos envía el cliente
                        String categoria = in.readUTF();
                        out.writeObject(productoDAO.obtenerPorCategoria(categoria));
                        // Forzamos a enviar la respuesta al cliente llamando a flush() después de escribir en el stream
                        out.flush();
                        break;

                    case 4:
                        // Crear un nuevo producto
                        // Leemos los datos del nuevo producto que nos envía el cliente
                        Producto p = (Producto) in.readObject();
                        // Realiza consulta a la base de datos
                        out.writeBoolean(productoDAO.crear(p));
                        // Forzamos a enviar la respuesta al cliente llamando a flush() después de escribir en el stream
                        out.flush();
                        break;

                    case 5:
                        // Actualizar el stock de un producto existente
                        // Leemos el ID del producto y el nuevo stock que nos envía el cliente
                        int idActualizar = in.readInt();
                        int nuevoStock = in.readInt();
                        System.out.println("ID del producto a actualizar: " + idActualizar);
                        System.out.println("Nuevo stock: " + nuevoStock);
                        out.writeBoolean(productoDAO.actualizarStock(idActualizar, nuevoStock));
                        // Forzamos a enviar la respuesta al cliente llamando a flush() después de escribir en el stream
                        out.flush();
                        break;

                    case 6:
                        // Eliminar un producto por su ID
                        // Leemos el ID del producto que nos envía el cliente
                        int idDelete = in.readInt();
                        System.out.println("ID del producto a eliminar: " + idDelete);
                        out.writeBoolean(productoDAO.eliminar(idDelete));
                        // Forzamos a enviar la respuesta al cliente llamando a flush() después de escribir en el stream
                        out.flush();
                        break;

                    case 7:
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
