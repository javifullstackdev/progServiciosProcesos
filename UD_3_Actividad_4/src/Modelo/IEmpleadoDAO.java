package Modelo;

import java.util.List;

public interface IEmpleadoDAO {

    List<Empleado> obtenerTodos();
    Empleado obtenerPorId(int idEmpleado);
    List<Empleado> obtenerPorDepartamento(String departamento);
    boolean eliminarEmpleado(int idEmpleado);
    boolean insertarEmpleado(Empleado nuevoEmpleado);

}
