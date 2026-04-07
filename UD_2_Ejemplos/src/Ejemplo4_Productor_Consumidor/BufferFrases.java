package UD_2_Ejemplos.src.Ejemplo4_Productor_Consumidor;

import java.util.LinkedList;
import java.util.Queue;

public class BufferFrases {

    private Queue<String> cola = new LinkedList<String>();

    // Método para el hilo procuctor, para añadir frases al buffer
    public synchronized void poner(String frase) {
        // Capacidad máxima 2
        while(cola.size() >= 2) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        cola.add(frase);
        // Los productores después de añadir una frase a la cola, usan notify / notifyAll para despertar a los hilos consumidores 
        // que están esperando a que el productor añada frases al buffer
        notifyAll();
    }

    // Método para el hilo consumidor, para sacar frases del buffer
    public synchronized String sacar() {

        // Si la cola está vacía, los hilos consumidores se quedan esperando a que el productor añada frases al buffer
        while(cola.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        String frase = cola.remove();

        // Despertamos a los hilos productores que están esperando a que 
        // el consumidor saque frases del buffer para añadir nuevas frases al buffer
        notifyAll();
        return frase;
    }



}
