public class MainRestaurante {

    public static void main(String[] args) {
        
        // Creamos el objeto compartido:
        Estanteria estanteriaCompartida = new Estanteria();

        // Creo los hilos para los 2 camareros y los 2 cocineros:
        Camarero cam1 = new Camarero("Camarero 1", estanteriaCompartida);
        Camarero cam2 = new Camarero("Camarero 2", estanteriaCompartida);

        Cocinero coc1 = new Cocinero("Cocinero 1", estanteriaCompartida);
        Cocinero coc2 = new Cocinero("Cocinero 2", estanteriaCompartida);

        // Comprobamos:
        cam1.start();
        cam2.start();
        coc1.start();
        coc2.start();
    }

}
