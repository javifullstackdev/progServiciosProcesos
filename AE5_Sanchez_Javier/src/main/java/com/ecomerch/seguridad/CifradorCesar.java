package com.ecomerch.seguridad;

public class CifradorCesar {

    // Desplazamiento fijo del cifrado César
    private static final int DESPLAZAMIENTO = 3;

    private CifradorCesar() {}

    // Ciframos:
    public static String cifrar(String texto) {
        return aplicarCesar(texto, DESPLAZAMIENTO);
    }

    // Desciframos:
    public static String descifrar(String texto) {
        return aplicarCesar(texto, -DESPLAZAMIENTO);
    }

    private static String aplicarCesar(String texto, int desplazamiento) {
        StringBuilder resultado = new StringBuilder();

        for (char c : texto.toCharArray()) {
            if (Character.isLetter(c)) {
                // Diferenciamos mayúsculas y minúsculas:
                char base = Character.isUpperCase(c) ? 'A' : 'a';

                // Calculamos la nueva letra (Uso 26 para evitar desplazamiento negativo):
                char nueva = (char) (base + ((c - base + desplazamiento + 26) % 26));
                resultado.append(nueva);
            } else {
                // Todo lo que no sea letras se conservan:
                resultado.append(c);
            }
        }

        return resultado.toString();
    }
}
