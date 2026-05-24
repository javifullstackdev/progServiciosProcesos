package com.ecomerch.seguridad;

import java.io.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n========================================");
            System.out.println("   EcoMerch S.A. - Sistema de acceso   ");
            System.out.println("========================================");
            System.out.println("  1. Registrar usuario");
            System.out.println("  2. Iniciar sesión");
            System.out.println("  3. Salir");
            System.out.println("========================================\n");
            System.out.print("Opción: ");

            opcion = leerEntero(sc);

            switch (opcion) {
                case 1 -> GestorUsuarios.registrarUsuario(sc);
                case 2 -> {
                    // login() devuelve {nombre, rol} si las credenciales son correctas, null si no
                    String[] sesion = GestorUsuarios.login(sc);
                    if (sesion != null) {
                        // Control de acceso: cada rol tiene su propio menú
                        if (sesion[1].equals("admin")) {
                            menuAdmin(sc, sesion[0]);
                        } else {
                            menuUsuario(sc);
                        }
                    }
                }
                case 3 -> System.out.println("\nHasta luego");
                default -> System.out.println("Opción no válida. Escribe 1, 2 o 3");
            }

        } while (opcion != 3);

        sc.close();
    }

    // Menú para administradores
    // Recibe el nombre del admin logueado para aplicar la protección de cuenta propia
    private static void menuAdmin(Scanner sc, String usuarioLogueado) {
        int opcion;

        do {
            System.out.println("\n========================================");
            System.out.println("         Panel de administrador         ");
            System.out.println("========================================");
            System.out.println("  1. Listar usuarios");
            System.out.println("  2. Borrar usuario");
            System.out.println("  3. Cambiar rol de usuario");
            System.out.println("  4. Salir");
            System.out.println("========================================\n");
            System.out.print("Opción: ");

            opcion = leerEntero(sc);

            switch (opcion) {
                case 1 -> GestorUsuarios.listarUsuarios();
                case 2 -> GestorUsuarios.borrarUsuario(sc, usuarioLogueado);
                case 3 -> GestorUsuarios.cambiarRol(sc, usuarioLogueado);
                case 4 -> System.out.println("Sesión cerrada");
                default -> System.out.println("Opción no válida. Escribe del 1 al 4");
            }

        } while (opcion != 4);
    }

    // Menú para usuarios
    private static void menuUsuario(Scanner sc) {
        int opcion;

        do {
            System.out.println("\n========================================");
            System.out.println("          Menú de usuario               ");
            System.out.println("========================================");
            System.out.println("  1. Cifrar con algoritmo César");
            System.out.println("  2. Descifrar con algoritmo César");
            System.out.println("  3. Salir");
            System.out.println("========================================\n");
            System.out.print("Opción: ");

            opcion = leerEntero(sc);

            switch (opcion) {
                case 1 -> cifrarConCesar(sc, true);
                case 2 -> cifrarConCesar(sc, false);
                case 3 -> System.out.println("Sesión cerrada");
                default -> System.out.println("Opción no válida. Escribe 1, 2 o 3");
            }

        } while (opcion != 3);
    }

    // Preguntamos al usuario si el texto que quiere cifrar lo va a introducir por teclado o desde un fichero
    private static void cifrarConCesar(Scanner sc, boolean cifrar) {
        System.out.println("  1. Introducir texto por teclado");
        System.out.println("  2. Leer texto desde fichero");
        System.out.print("Elige el origen: ");

        int origen = leerEntero(sc);

        if (origen == 1) {
            System.out.print(cifrar ? "Texto a cifrar: " : "Texto a descifrar: ");
            String texto = sc.nextLine();
            String resultado = cifrar ? CifradorCesar.cifrar(texto) : CifradorCesar.descifrar(texto);
            System.out.println("Resultado: " + resultado);
        } else if (origen == 2) {
            System.out.print("Ruta del fichero: ");
            String ruta = sc.nextLine().trim();
            procesarFichero(ruta, cifrar);
        } else {
            System.out.println("Opción no válida");
        }
    }

    // Lee el contenido de un fichero de texto y aplica el cifrado o descifrado César
    private static void procesarFichero(String ruta, boolean cifrar) {
        File fichero = new File(ruta);

        if (!fichero.exists() || !fichero.isFile()) {
            System.out.println("El fichero no existe o la ruta no es válida");
            return;
        }

        try {
            StringBuilder contenido = new StringBuilder();
            try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    contenido.append(linea).append("\n");
                }
            }

            String texto = contenido.toString().stripTrailing();
            if (texto.startsWith("\uFEFF")) {
                texto = texto.substring(1);
            }
            String resultado = cifrar ? CifradorCesar.cifrar(texto) : CifradorCesar.descifrar(texto);
            System.out.println("Resultado:\n" + resultado);

            // Generamos el nombre del fichero de salida añadiendo _cifrado o _descifrado antes del .txt
            String sufijo = cifrar ? "_cifrado" : "_descifrado";
            String nombreSalida;
            if (ruta.contains(".")) {
                int punto = ruta.lastIndexOf('.');
                nombreSalida = ruta.substring(0, punto) + sufijo + ruta.substring(punto);
            } else {
                nombreSalida = ruta + sufijo;
            }

            // Guardamos el resultado en el fichero de salida
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreSalida))) {
                bw.write(resultado);
            }
            System.out.println("Resultado guardado en: " + nombreSalida);

        } catch (IOException e) {
            System.out.println("Error al procesar el fichero: " + e.getMessage());
        }
    }

    // Método para leer un entero
    private static int leerEntero(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
