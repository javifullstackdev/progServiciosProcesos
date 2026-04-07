package Ejercicio5;

public class Cliente {

    private String nombre;
    private int [] productos;

    // Constructor
    public Cliente(String nombre, int[] productos) {
        this.nombre = nombre;
        this.productos = productos;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public int[] getProductos() {
        return productos;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setProductos(int[] productos) {
        this.productos = productos;
    }

}
