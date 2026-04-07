package Modelo;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO implements IEmpleadoDAO {

    /*
     * Clase DAO (Data Access Object) para gestionar las operaciones CRUD (Create, Read, Update, Delete)
     * de la entidad Empleado en la base de datos.
     */

    // 1. Listar todos los empleados
    public synchronized List<Empleado> obtenerTodos() {

        List<Empleado> listaEmpleados = new ArrayList<Empleado>();

        try {
            // Obtenemos la conexión a la base de datos utilizando DBConnection.getConnection()
            Connection con = DBConnection.getConnection();

            // String con la consulta a realizar
            // Consultas SQL para obtener todos los empleados
            String sql = "SELECT * FROM empleados";

            // Objeto que nos permitirá ejecutar la consulta
            // Utilizaremos Statement para ejecutar la consulta SQL
            Statement st = con.createStatement();

            // Ejecutamos la consulta y obtenemos el resultado
            // Esto nos va a devolver un ResultSet (cursor o iterador)
            // con los datos de los empleados sobre el que podremos iterar para crear objetos Empleado
            ResultSet rs = st.executeQuery(sql);

            // Iteramos sobre el ResultSet para crear objetos Empleado
            while (rs.next()) {
                Empleado e = mapearEmpleado(rs);
                listaEmpleados.add(e);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }
        
        
        return listaEmpleados;
    }

    //2. Buscar un empleado por su ID
    public synchronized Empleado obtenerPorId (int idEmpleado) {

        // Consultas preparadas para buscar empleados por departamento

        try {

            // Obtenemos la conexión a la base de datos utilizando DBConnection.getConnection()
            Connection con = DBConnection.getConnection();

            // Por cada parámetro de la consulta, añadimos un ? en la consulta SQL y luego asignamos el valor utilizando el método set del PreparedStatement
            String sql = "SELECT * FROM empleados WHERE id = ?";

            // Creamos consulta preparada utilizando el método prepareStatement de la conexión
            PreparedStatement ps = con.prepareStatement(sql);

            // Reemplazamos el ? por el valor del ID utilizando el método setInt del PreparedStatement
            ps.setInt(1, idEmpleado);

            // Ejecutamos la consulta preparada y obtenemos el resultado
            // Esto nos va a devolver un ResultSet (cursor o iterador)
            // con los datos de los empleados sobre el que podremos iterar para crear objetos Empleado
            ResultSet rs = ps.executeQuery();

            // Comprobamos si la consulta devuelve un resultado
            if (rs.next()) {
                // Creo un empleado y lo añado al arraylist
                Empleado e = mapearEmpleado(rs);
                return e;
            }

        } catch (SQLException e) {

            e.printStackTrace();
            
        }

        return null;
    }

    // 3. Buscar empleados por departamento
    public synchronized List<Empleado> obtenerPorDepartamento(String departamento) {

        // Consultas preparadas para buscar empleados por departamento
        List<Empleado> listaEmpleados = new ArrayList<Empleado>();

        try {

            // Obtenemos la conexión a la base de datos utilizando DBConnection.getConnection()
            Connection con = DBConnection.getConnection();

            // Por cada parámetro de la consulta, añadimos un ? en la consulta SQL y luego asignamos el valor utilizando el método set del PreparedStatement
            String sql = "SELECT * FROM empleados WHERE departamento = ?";

            // Creamos consulta preparada utilizando el método prepareStatement de la conexión
            PreparedStatement ps = con.prepareStatement(sql);

            // Reemplazamos el ? por el valor del departamento utilizando el método setString del PreparedStatement
            ps.setString(1, departamento);

            // Ejecutamos la consulta preparada y obtenemos el resultado
            // Esto nos va a devolver un ResultSet (cursor o iterador)
            // con los datos de los empleados sobre el que podremos iterar para crear objetos Empleado
            ResultSet rs = ps.executeQuery();

            // Iteramos sobre el ResultSet para crear objetos Empleado
            while (rs.next()) {
                Empleado e = mapearEmpleado(rs);
                listaEmpleados.add(e);
            }

        } catch (SQLException e) {

            e.printStackTrace();
            
        }
        
        return listaEmpleados;
    }

    // Vamos a hacer una función privada para no repetir código en las funciones de búsqueda
    private Empleado mapearEmpleado (ResultSet rs) throws SQLException {

        int id = rs.getInt("id");
        String nombre = rs.getString("nombre");
        String apellido = rs.getString("apellido");
        String departamento1 = rs.getString("departamento");
        String puesto = rs.getString("puesto");
        double salario = rs.getDouble("salario");

        // Creo un empleado y lo añado al arraylist
        Empleado e = new Empleado(id, nombre, apellido, departamento1, puesto, salario);
        return e;
    }

    @Override
    public synchronized boolean eliminarEmpleado(int idEmpleado) {
        try {
            // Obtenemos la conexión a la base de datos utilizando DBConnection.getConnection()
            Connection con = DBConnection.getConnection();

            // String con la consulta a realizar
            String sql = "DELETE FROM empleados WHERE id = ?";

             // Creamos consulta preparada utilizando el método prepareStatement de la conexión y le pasamos la consulta SQL con el ? como parámetro
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idEmpleado);

            // Ejecutamos la consulta y obtenemos el resultado
            // Esto nos va a devolver un entero con el número de filas afectadas por la consulta
            int filas = ps.executeUpdate();
            
            return filas > 0; // Si filas es mayor que 0, significa que se ha eliminado al menos un empleado, 
            // por lo que devolvemos true. Si filas es igual a 0, significa que no se ha eliminado ningún empleado, por lo que devolvemos false.

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

    @Override
    public synchronized boolean insertarEmpleado(Empleado nuevoEmpleado) {
        
        try {
            // Obtenemos la conexión a la base de datos utilizando DBConnection.getConnection()
            Connection con = DBConnection.getConnection();

            // String con la consulta a realizar
            String sql = "INSERT INTO empleados (nombre, apellido, departamento, puesto, salario) VALUES (?, ?, ?, ?, ?)";

            // Creamos consulta preparada utilizando el método prepareStatement de la conexión y le pasamos la consulta SQL con el ? como parámetro
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nuevoEmpleado.getNombre());
            ps.setString(2, nuevoEmpleado.getApellido());
            ps.setString(3, nuevoEmpleado.getDepartamento());
            ps.setString(4, nuevoEmpleado.getPuesto());
            ps.setDouble(5, nuevoEmpleado.getSalario());

            // Ejecutamos la consulta y obtenemos el resultado
            // Esto nos va a devolver un entero con el número de filas afectadas por la consulta
            int filas = ps.executeUpdate();
            
            return filas > 0; // Si filas es mayor que 0, significa que se ha insertado al menos un empleado, 
            // por lo que devolvemos true. Si filas es igual a 0, significa que no se ha insertado ningún empleado, por lo que devolvemos false.

        } catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }

}
