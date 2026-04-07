package Ejercicio1;

public class Principal {

    public static void main(String[] args) {

    /* Ejercicio 1: Escribe un programa que:
    *- Obtenga el objeto Thread correspondiente al hilo actual de ejecución.
    *- Muestre informacióna cerca de él: identificador, nombre, estado y prioridad.
    *- Cambiar el nombre, la prioridad del hilo y detener la ejecución durante dos segundos
    *- Vuelve a mostrar sus datos llamando al método toString()

    Este programa no tiene que crear ningún hilo, solo mostrar información sobre el hilo actualmente en ejecución.
    */

    Thread hiloPrincipal = Thread.currentThread();
    System.out.println(hiloPrincipal);

    // Mostramos información del hilo principal
    System.out.println("Identificador: " + hiloPrincipal.getId());
    System.out.println("Nombre: " + hiloPrincipal.getName());
    System.out.println("Estado: " + hiloPrincipal.getState());
    System.out.println("Prioridad: " + hiloPrincipal.getPriority());

    
    // Modificamos la información del hilo principal

    hiloPrincipal.setName("PSP");
    hiloPrincipal.setPriority(10);
    try {
        hiloPrincipal.sleep(2000);

    } catch (InterruptedException e) {
        
        e.printStackTrace();
    }

    System.out.println(hiloPrincipal.toString());
        
    }

}
