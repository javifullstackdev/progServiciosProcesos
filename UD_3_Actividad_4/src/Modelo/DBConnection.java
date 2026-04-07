package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
* Clase para gestionar la conexión a la base de datos MySQL
*/

public class DBConnection {

    // Constantess para la conexión a la base de datos
    // 1. Una url de conexión que incluya el nombre de la base de datos (empresa) y el puerto (3306)
    // La estructura es jdbc:mysql://[host]:[puerto]/[nombre_base_datos]
    private static final String URL = "jdbc:mysql://localhost:3306/empresa";

    // Usuario y contraseña para la conexión a la base de datos
    private static final String USER = "root";
    private static final String PASSWORD = ""; 

    // Ahora necesitamos un objeto Connection para gestionar la conexión a la base de datos
    public static Connection getConnection() throws SQLException {
        // Aquí implementaremos el código para establecer la conexión a la base de datos
        // Utilizaremos DriverManager.getConnection(URL, USER, PASSWORD) para obtener la conexión
        // También es importante manejar las excepciones que puedan ocurrir durante la conexión
        return DriverManager.getConnection(URL, USER, PASSWORD);
    };

}
