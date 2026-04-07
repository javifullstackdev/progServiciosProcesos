package Ejercicio1;

public class Colecta {

    private int recaudacion;
    private int numeroIngresos;
    private int maximoRecaudacion;

    // Constructor
    public Colecta(int maximoRecaudacion) {
        this.recaudacion = 0;
        this.numeroIngresos = 0;
        this.maximoRecaudacion = maximoRecaudacion;
    }

    // Método usado por los hilos colectores
    synchronized public void addRecaudacion(int cantidad) {
        
        // Actualizamos la recuadación y el número de ingresos
        if(this.recaudacion + cantidad > this.maximoRecaudacion) {
            this.recaudacion = this.maximoRecaudacion;
        } else {
            this.recaudacion += cantidad;
        }

        numeroIngresos++;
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
