package Ejercicio3;

import java.util.LinkedList;
import java.util.Queue;

public class ColeccionCircunferencias {

    private Queue<Circunferencia> cola = new LinkedList<Circunferencia>();

    // Método llamado por los hilos productores
    synchronized public void addCircunferencia(Circunferencia c) {

        while(cola.size() >= 3) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        cola.add(c);
        notifyAll();
    }

    // Método llamado por los hilos consumidores
    synchronized public Circunferencia sacarCircunferencia() {

        // No se pueden sacar elementos de la cola si está vacía
        while(cola.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        Circunferencia c =  cola.peek();
        notifyAll();
        return c;
    }

}
