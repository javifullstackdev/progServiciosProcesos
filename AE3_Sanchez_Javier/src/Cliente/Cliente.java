package Cliente;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.List;
import Modelo.Producto;
import Utils.Utilidades;


public class Cliente {

    // Modularizamos el código del menú en un método para que el main() esté más limpio y sea más fácil de leer

    public static void mostrarMenu() {
        System.out.println("\n----------- MENÚ -----------");
        System.out.println("1. Listar todos los productos");
        System.out.println("2. Buscar un producto por su ID");
        System.out.println("3. Buscar productos por categoría");
        System.out.println("4. Crear un nuevo producto");
        System.out.println("5. Actualizar stock de un producto existente");
        System.out.println("6. Eliminar un producto por su ID");
        System.out.println("7. Salir");
        System.out.println("----------------------------\n");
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
                opcion = utils.leerEnteroRango("Introduce una opción [1-7]: ", 1, 7);

                // Enviar petición al servidor utilizando el stream de salida
                out.writeInt(opcion); // En este caso, la petición es listar todos los productos, que corresponde a la opción 1 del menú del servidor
                out.flush(); // Es importante llamar a flush() después de escribir en el stream para asegurarnos de que los datos se envían al servidor
                
                // Dependiente de la opción que pongamos, el servidor nos va a enviar un tipo de dato u otro, por lo que tenemos que leer la respuesta del servidor utilizando el stream de entrada y hacer un cast al tipo de dato que esperamos recibir
                switch (opcion) {

                    case 1:
                        // Listar todos los productos
                        List<Producto> productos = (List<Producto>) in.readObject();
                        
                        // Mostrar los productos recibidos del servidor
                        utils.mostrarListaProductos(productos);
                        break;

                    case 2:
                        // Buscar un producto por su ID
                        // Pedimos al usuario el ID del producto que quiere buscar
                        int idProducto = utils.leerEntero("Introduce el ID del producto a buscar: ");

                        // Enviamos el ID del producto al servidor para que lo busque en la base de datos
                        out.writeInt(idProducto);
                        // Forzamos el envío de los datos al servidor
                        out.flush();
                        // Leemos la respuesta del servidor, que en este caso va a ser un objeto Producto con los datos del producto que hemos buscado  
                        Producto p = (Producto)in.readObject();

                        // Comprobamos que el servidor nos devuelve un producto (si el producto no existe, el servidor nos devuelve null)
                        if (p != null) {
                            System.out.println("Producto encontrado: " + p);
                        } else {
                            System.out.println("Producto no encontrado");
                        }
                        break;

                    case 3:
                        // Buscar producto por categoría
                        // Pedimos al usuario el nombre de la categoría del producto que quiere buscar
                        String categoria = utils.leerTexto("Introduce el nombre de la categoría: ");

                        // Enviamos el nombre de la categoría al servidor para que busque en la base de datos los productos que pertenecen a esa categoría
                        out.writeUTF(categoria);
                        // Forzamos el envío de los datos al servidor
                        out.flush();

                        // Leemos la respuesta del servidor, que en este caso va a ser una lista de productos que pertenecen a la categoría que hemos buscado
                        List<Producto> productosCategoria = (List<Producto>) in.readObject();

                        // Mostramos la lista de productos de la categoría recibida del servidor
                        utils.mostrarListaProductos(productosCategoria);

                        break;

                    case 4:
                        // Insertar un nuevo producto
                        String nombre = utils.leerTexto("Introduce el nombre del nuevo producto: ");
                        String cat = utils.leerTexto("Introduce la categoría del nuevo producto: ");
                        double precio = utils.leerDouble("Introduce el precio del nuevo producto: ");
                        int stock = utils.leerEntero("Introduce el stock del nuevo producto: ");
                        
                        // Creamos el objeto Producto con los datos del nuevo producto
                        Producto nuevoProducto = new Producto(nombre, cat, precio, stock);
                        
                        // Enviamos el objeto producto con los datos del nuevo producto al servidor para que lo inserte en la base de datos
                        out.writeObject(nuevoProducto);
                        // Forzamos el envío de los datos al servidor
                        out.flush();

                        // Recibimos la respuesta del servidor, que en este caso va a ser un booleano indicando si se ha insertado el producto correctamente o no
                        if(in.readBoolean()) {
                            System.out.println("Producto insertado correctamente");
                        } else {
                            System.out.println("No se pudo insertar el producto");

                        }
                        break;

                    case 5:
                        // Actualizar el stock de un producto existente
                        int idActualizar = utils.leerEntero("Introduce el ID del producto a actualizar: ");
                        int nuevoStock = utils.leerEntero("Introduce el nuevo stock del producto: ");

                        if (nuevoStock < 0) {
                            System.out.println("Error: el stock no puede ser negativo");
                            break;
                        }

                        // Enviamos el ID del producto y el nuevo stock al servidor para que actualice el stock del producto en la base de datos
                        out.writeInt(idActualizar);
                        out.writeInt(nuevoStock);
                        // Forzamos el envío de los datos al servidor
                        out.flush();
                        // Recibimos la respuesta del servidor, que en este caso va a ser un booleano indicando si se ha actualizado el stock del producto correctamente o no
                        if(in.readBoolean()) {
                            System.out.println("Stock actualizado correctamente");
                        } else {
                            System.out.println("Error: No se pudo actualizar el stock.");
                        }

                        break;

                    case 6: 
                        // Eliminar un producto
                        int idDelete = utils.leerEntero("Introduce el ID del producto a eliminar: ");
                        out.writeInt(idDelete);
                        // Forzamos el envío de los datos al servidor
                        out.flush();
                        // Leemos la respuesta del servidor, que en este caso va a ser un booleano indicando si se ha eliminado el producto correctamente
                        if (in.readBoolean()) {
                            System.out.println("Producto eliminado correctamente");
                        } else {
                            System.out.println("Error: No se pudo eliminar el producto");
                        }

                        break;

                    case 7:
                        System.out.println("Saliendo...");
                        socketCliente.close();
                        break;
                
                    default:
                        System.out.println("Opción no válida");
                        break;
                }


            } while (opcion != 7); // La opción 7 es salir

        } catch (IOException | ClassNotFoundException e) {

            e.printStackTrace();

        }

    }

}
