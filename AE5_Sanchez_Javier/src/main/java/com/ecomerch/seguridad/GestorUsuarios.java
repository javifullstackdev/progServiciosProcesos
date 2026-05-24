package com.ecomerch.seguridad;

import java.io.*;
import java.util.Scanner;

public class GestorUsuarios {

    // Carpeta donde se guarda un fichero .txt por cada usuario registrado
    private static final String CARPETA_USUARIOS = "usuarios";

    private GestorUsuarios() {}


    // Pedimos el nombre al usuario:
    public static void registrarUsuario(Scanner sc) {
        System.out.print("\nNombre de usuario: ");
        String nombre = sc.nextLine().trim(); // Con trim() eliminamos los espacios antes y después

        
        // No dejamos que el usuario use / o \\ para evitar ataques:
        if (nombre.isEmpty() || nombre.contains("/") || nombre.contains("\\") || nombre.contains("..")) {
            System.out.println("\nNombre de usuario no válido");
            return;
        }

        File fichero = new File(CARPETA_USUARIOS + File.separator + nombre + ".txt");

        // Si ya existe el archivo significa que ese usuario ya está registrado
        if (fichero.exists()) {
            System.out.println("\nEse usuario ya existe. Elige otro nombre");
            return;
        }

        System.out.print("Contraseña: ");
        String password = sc.nextLine();

        System.out.print("Rol (admin / usuario): ");
        String rol = sc.nextLine().trim().toLowerCase();

        if (!rol.equals("admin") && !rol.equals("usuario")) {
            System.out.println("\nRol no válido. Escribe 'admin' o 'usuario'");
            return;
        }

        // Creo la carpeta usuarios/ si todavía no existe
        new File(CARPETA_USUARIOS).mkdirs();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fichero))) {
            bw.write(rol);
            bw.newLine();
            // Guardamos solo el hash, nunca la contraseña en texto plano
            bw.write(HashUtils.hashear(password));
        } catch (IOException e) {
            System.out.println("\nError al guardar el usuario: " + e.getMessage());
            return;
        }

        System.out.println("\nUsuario '" + nombre + "' registrado correctamente");
    }

    
    // Comprobamos las credenciales introducidas por el usuario:
    // Devuelve String[] {nombre, rol} si el login es correcto, o null si falla
    public static String[] login(Scanner sc) {
        System.out.print("Nombre de usuario: ");
        String nombre = sc.nextLine().trim();

        File fichero = new File(CARPETA_USUARIOS + File.separator + nombre + ".txt");

        // Si no existe el fichero, el usuario no está registrado;
        if (!fichero.exists()) {
            System.out.println("\nUsuario o contraseña incorrectos");
            // Uso el mismo mensaje tanto para error en usuario como en contraseña para no dar pistas
            return null;
        }

        System.out.print("Contraseña: ");
        String password = sc.nextLine();

        try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
            String rol = br.readLine();
            String hashGuardado = br.readLine();

            // Hasheamos lo que acaba de escribir el usuario y comparamos con lo almacenado
            String hashIntroducido = HashUtils.hashear(password);

            if (hashIntroducido.equals(hashGuardado)) {
                System.out.println("\nHola, " + nombre + " [" + rol + "]");
                return new String[]{nombre, rol};
            } else {
                System.out.println("\nUsuario o contraseña incorrectos");
                return null;
            }

        } catch (IOException e) {
            System.out.println("\nError al leer los datos del usuario: " + e.getMessage());
            return null;
        }
    }

    // Listamos los usuarios:
    public static void listarUsuarios() {
        File carpeta = new File(CARPETA_USUARIOS);
        File[] ficheros = carpeta.listFiles((dir, name) -> name.endsWith(".txt"));

        if (ficheros == null || ficheros.length == 0) {
            System.out.println("\nNo hay usuarios registrados");
            return;
        }

        System.out.println("\n--- Usuarios registrados ---");
        for (File f : ficheros) {
            try (BufferedReader br = new BufferedReader(new FileReader(f))) {
                String rol = br.readLine();
                // Eliminamos la extensión .txt para mostrar solo el nombre de usuario
                String nombre = f.getName().replace(".txt", "");
                System.out.println("  " + nombre + " -> " + rol);
            } catch (IOException e) {
                System.out.println("  Error al leer " + f.getName());
            }
        }
        System.out.println("----------------------------");
    }

    // Eliminanos el fichero del usuario para borrarlo completamente:
    // usuarioActual es el admin que está logueado, para que no pueda borrarse a sí mismo
    public static void borrarUsuario(Scanner sc, String usuarioActual) {
        System.out.print("Nombre del usuario a borrar: ");
        String nombre = sc.nextLine().trim();

        // Protección del administrador principal: un admin no puede eliminar su propia cuenta
        if (nombre.equals(usuarioActual)) {
            System.out.println("No puedes eliminar tu propia cuenta mientras tienes la sesión activa");
            return;
        }

        File fichero = new File(CARPETA_USUARIOS + File.separator + nombre + ".txt");

        if (!fichero.exists()) {
            System.out.println("El usuario '" + nombre + "' no existe");
            return;
        }

        if (fichero.delete()) {
            System.out.println("Usuario '" + nombre + "' eliminado correctamente");
        } else {
            System.out.println("Error al eliminar el usuario");
        }
    }

    // Cambiamos el rol de un usuario sin modificar su contraseña:
    // usuarioActual es el admin logueado, para que no pueda cambiarse su propio rol
    public static void cambiarRol(Scanner sc, String usuarioActual) {
        System.out.print("Nombre del usuario al que cambiar el rol: ");
        String nombre = sc.nextLine().trim();

        // Protección del administrador principal: un admin no puede cambiarse su propio rol
        if (nombre.equals(usuarioActual)) {
            System.out.println("No puedes cambiar tu propio rol mientras tienes la sesión activa");
            return;
        }

        File fichero = new File(CARPETA_USUARIOS + File.separator + nombre + ".txt");

        if (!fichero.exists()) {
            System.out.println("El usuario '" + nombre + "' no existe");
            return;
        }

        try {
            String rolActual, hashGuardado;

            // Leemos el fichero para obtener rol y hash actuales
            try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
                rolActual = br.readLine();
                hashGuardado = br.readLine();
            }

            // Alternamos el rol sin tocar la contraseña
            String nuevoRol = rolActual.equals("admin") ? "usuario" : "admin";

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(fichero))) {
                bw.write(nuevoRol);
                bw.newLine();
                bw.write(hashGuardado);
            }

            System.out.println("Rol de '" + nombre + "' cambiado: " + rolActual + " -> " + nuevoRol);

        } catch (IOException e) {
            System.out.println("Error al cambiar el rol: " + e.getMessage());
        }
    }
}
