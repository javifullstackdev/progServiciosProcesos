package Ejercicio2;

public class Colecta {

    private int recaudacion;
    private int numeroIngresos;
    private int numeroRetiradas;
    private int maximoRecaudacion;

    // Constructor
    public Colecta(int maximoRecaudacion) {
        this.recaudacion = 0;
        this.numeroIngresos = 0;
        this.numeroRetiradas = 0;
        this.maximoRecaudacion = maximoRecaudacion;
    }

    // Método usado por los hilos recolectores
    synchronized public void addRecaudacion(int cantidad) {

        // Comprobar que no se ha llegado al límite
        while(this.recaudacion > this.maximoRecaudacion) {

            System.out.println("No se puede ingresar " + cantidad + " tenemos " + recaudacion);

            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println("Error en addRecaudacion");
                e.printStackTrace();
            }

        }

        // Actualizamos la recuadación y el número de ingresos
        this.recaudacion += cantidad;
        numeroIngresos++;
        // Notify para los hilos consumidores que puedan estar esperando para retirar dinero
        notifyAll();
    }

    //Método usado por los hilos consumidores
    synchronized public void sacarRecaudacion(int cantidad) {
        // Comprobar que hay dinero suficiente para sacar la cantidad
        while(this.recaudacion - cantidad < 0) {
            System.out.println("No se puede retirar " + cantidad + " tenemos " + recaudacion);
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println("Error en sacarRecaudacion");
                e.printStackTrace();
            }
        }

        // Actualizamos la recaudación y el número de retiradas
        this.recaudacion -= cantidad;
        numeroRetiradas++;
        // Notify para los hilos recolectores que puedan estar esperando para ingresar dinero
            notifyAll();
    }

    // Getters y Setters
    synchronized public int getRecaudacion() {
        return recaudacion;
    } 
    
    synchronized public int getNumeroIngresos() {
        return this.numeroIngresos;
    }

    public int getMaximoRecaudacion() {
        return this.maximoRecaudacion;
    }

}
