package Modelo;

import java.util.List;

// Interfaz que define las operaciones sobre la tabla productos

public interface IProductoDAO {

    List<Producto> obtenerTodos();
    Producto obtenerPorId(int id);
    List<Producto> obtenerPorCategoria(String categoria);
    boolean crear(Producto producto);
    boolean actualizarStock(int id, int nuevoStock);
    boolean eliminar(int id);

}
