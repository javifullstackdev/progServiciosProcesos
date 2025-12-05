public class Potencia {

    public static void main(String[] args) {
        
        if(args.length != 2) {
            System.err.println("Debe recibir dos argumentos");
            System.exit(1);
        }

        int base = 0;
        int exponente = 0;

        try {

            base = Integer.parseInt(args[0]);
            exponente = Integer.parseInt(args[1]);

        } catch (Exception e) {

            System.err.println("Los parámetros deben ser números enteros");
            System.exit(2);

        }
        
        double resultado = Math.pow(base, exponente);
        System.out.println(resultado);

    }

}
