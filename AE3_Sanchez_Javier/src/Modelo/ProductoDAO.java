package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


// Clase DAO que implementa las operaciones sobre la tabla productos de la base de datos

public class ProductoDAO implements IProductoDAO {

    // 1. Listar todos los productos
    @Override
    public synchronized List<Producto> obtenerTodos() {

        List<Producto> listaProductos = new ArrayList<Producto>();

        try {
            // Obtenemos la conexión a la base de datos utilizando DBConnection.getConnection()
            Connection con = DBConnection.getConnection();

            // String con la consulta a realizar
            String sql = "SELECT * FROM productos";

            // Creamos consulta preparada utilizando el método prepareStatement de la conexión
            PreparedStatement ps = con.prepareStatement(sql);

            // Ejecutamos la consulta preparada y obtenemos el resultado
            // Esto nos va a devolver un ResultSet (cursor o iterador)
            // con los datos de los productos sobre el que podremos iterar para crear objetos Producto
            ResultSet rs = ps.executeQuery();
                
            // Iteramos sobre el ResultSet para crear objetos Producto y añadirlos a la lista
            while (rs.next()) {
                listaProductos.add(mapear(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return listaProductos;
    }

    // 2. Buscar un producto por su ID
    @Override
    public synchronized Producto obtenerPorId(int id) {
        String sql = "SELECT * FROM productos WHERE id = ?";

        try {

            // Obtenemos la conexión a la base de datos utilizando DBConnection.getConnection()
            Connection con = DBConnection.getConnection();

            // Creamos consulta preparada utilizando el método prepareStatement de la conexión
            PreparedStatement ps = con.prepareStatement(sql);

            // Reemplazamos el ? por el valor del ID utilizando el método setInt del PreparedStatement
            ps.setInt(1, id);

            // Ejecutamos la consulta preparada y obtenemos el resultado
            // Esto nos va a devolver un ResultSet (cursor o iterador)
            // con los datos de los empleados sobre el que podremos iterar para crear objetos Empleado
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return mapear(rs);

            }
        

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }

    // 3. Buscar productos por categoría
    @Override
    public synchronized List<Producto> obtenerPorCategoria(String categoria) {

        List<Producto> lista = new ArrayList<>();

        try {

            // Obtenemos la conexión a la base de datos utilizando DBConnection.getConnection()
            Connection con = DBConnection.getConnection();

            // Creamos consulta preparada utilizando el método prepareStatement de la conexión
            String sql = "SELECT * FROM productos WHERE categoria = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            // Reemplazamos el ? por el valor del departamento utilizando el método setString del PreparedStatement
            ps.setString(1, categoria);

            // Ejecutamos la consulta preparada y obtenemos el resultado
            ResultSet rs = ps.executeQuery();

            // Iteramos sobre el ResultSet para crear objetos Producto y añadirlos a la lista
            while (rs.next()) {
                lista.add(mapear(rs));
            }
            

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return lista;
    }

    // 4. Crear un nuevo producto
    @Override
    public synchronized boolean crear(Producto producto) {
        String sql = "INSERT INTO productos (nombre, categoria, precio, stock) VALUES (?, ?, ?, ?)";

        try {
            // Obtenemos la conexión a la base de datos utilizando DBConnection.getConnection()
            Connection con = DBConnection.getConnection();

            // Creamos consulta preparada utilizando el método prepareStatement de la conexión
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getCategoria());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getStock());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // 5. Actualizar el stock de un producto existente
    @Override
    public synchronized boolean actualizarStock(int id, int nuevoStock) {
        if (nuevoStock < 0) {
            return false;
        }

        String sql = "UPDATE productos SET stock = ? WHERE id = ?";

        try {
            
            // Obtenemos la conexión a la base de datos utilizando DBConnection.getConnection()
            Connection con = DBConnection.getConnection();

            // Creamos consulta preparada utilizando el método prepareStatement de la conexión
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, nuevoStock);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;
    }

    // 6. Eliminar un producto por su ID
    @Override
    public synchronized boolean eliminar(int id) {
        String sql = "DELETE FROM productos WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Método auxiliar para construir un Producto a partir de un ResultSet
    private Producto mapear(ResultSet rs) throws SQLException {
        return new Producto(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("categoria"),
                rs.getDouble("precio"),
                rs.getInt("stock")
        );
    }

}
