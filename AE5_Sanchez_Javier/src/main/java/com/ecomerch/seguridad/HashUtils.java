package com.ecomerch.seguridad;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;

public class HashUtils {

    private HashUtils() {}

    public static String hashear(String password) {
        try {
            // Usamos MessageDigest para definir el algoritmo de encriptación:
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            // Obtenemos los bytes usando UTF-8:
            byte[] bytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));

            // Pasamos el array de bytes a hexadecimal:
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();

        } catch (NoSuchAlgorithmException e) {

            throw new RuntimeException("SHA-256 no disponible en esta JVM", e);
        }
    }
}
