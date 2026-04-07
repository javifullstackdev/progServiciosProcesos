package Modelo;

import java.io.Serializable;

//Clase POJO (Plain Old Java Object) que representa a un empleado
    /*
    * id INT AUTO_INCREMENT PRIMARY KEY, 
    * nombre VARCHAR(50) NOT NULL, 
    * apellido VARCHAR(50) NOT NULL, 
    * departamento VARCHAR(50) NOT NULL, 
    * puesto VARCHAR(50) NOT NULL, 
    * salario DECIMAL(10,2) NOT NULL
    */

public class Empleado implements Serializable { 
    
    // Implementamos Serializable para poder enviar objetos de esta clase a través del socket

    // Definimos un atributo para cada columna de la tabla empleados

    private static final long serialVersionUID = 1L; // Para la serialización

    private int id;  // Autoincremental, por lo que no lo incluiremos en el constructor para insertar nuevos empleados, pero sí lo incluiremos en el constructor para crear objetos Empleado a partir de los datos obtenidos de la base de datos
    private String nombre;
    private String apellido;
    private String departamento;
    private String puesto;
    private double salario;

    // Constructor
    public Empleado(String nombre, String apellido, String departamento, String puesto, double salario) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.departamento = departamento;
        this.puesto = puesto;
        this.salario = salario;
    }

    // Constructor
    public Empleado(int id, String nombre, String apellido, String departamento, String puesto, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.departamento = departamento;
        this.puesto = puesto;
        this.salario = salario;
    }

    // Getters y setters
    public int getId() {
        return id;
    }   

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }


    // Método toString para mostrar la información del empleado
    @Override
    public String toString() {
        return "Empleado{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", departamento='" + departamento + '\'' +
                ", puesto='" + puesto + '\'' +
                ", salario=" + salario +
                '}';
    }
}
