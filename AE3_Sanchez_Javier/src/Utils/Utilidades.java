package Utils;

import java.util.List;
import java.util.Scanner;

import Modelo.Producto;

public class Utilidades {

    public static final int PUERTO = 5000;

    public static final String DIRECCION = "localhost";

    private final Scanner scan; // Cada cliente tendrá su propio Scanner

    public Utilidades() {
        this.scan = new Scanner(System.in);
    }

    public int leerEntero(String mensaje) {
        int num = 0;

        boolean error = false;

        do {
            error = false;
            try {
                System.out.println(mensaje);
                num = Integer.parseInt(scan.nextLine());
                if(num < 0) {
                    System.out.println("El número no puede ser negativo");
                    error = true;
                }

            } catch (Exception e) {

                System.out.println(mensaje);
                error = true;

            }
        } while(error);

        return num;
    }

    public double leerDouble(String mensaje) {
        double num = 0;

        boolean error = false;

        do {
            error = false;
            try {
                System.out.println(mensaje);
                num = Double.parseDouble(scan.nextLine());
                if(num < 0) {
                    System.out.println("El número no puede ser negativo");
                    error = true;
                }

            } catch (Exception e) {

                System.out.println(mensaje);
                error = true;

            }
        } while(error);

        return num;
    }

    public int leerEnteroRango(String mensaje, int min, int max) {
        int num = 0;

        boolean error = false;

        do {
            error = false;
            try {
                System.out.println(mensaje);
                num = Integer.parseInt(scan.nextLine());

                if (num < min || num > max) {
                    System.out.println("El número debe estar entre " + min + " y " + max);
                    error = true;
                }

            } catch (Exception e) {

                System.out.println(mensaje);
                error = true;

            }

        } while(error);

        return num;
    }

    public String leerTexto(String mensaje) {
        String texto = "";

        do {
            System.out.println(mensaje);
            texto = scan.nextLine();
            if(texto.trim().isEmpty()) {
                System.out.println("El texto no puede estar vacío");
            }

        } while(texto.trim().isEmpty());

        return texto;
    }

    public void mostrarListaProductos(List<Producto> productos) {
        if(productos.isEmpty()) {
            System.out.println("No se han encontrado productos");
            return;
        }
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

}

