package unidad2;

import java.util.Scanner;

public class frases {
    public static void main(String[] args) {

        /**
         * Enunciado: Escribe un programa que lea una frase y muestre:
         * – Cuántos caracteres tiene (incluidos los espacios).
         * – Cuántas vocales tiene (mayúsculas o minúsculas).
         * – Cuántas letras mayúsculas tiene.
         * – Cuántas palabras tiene (las palabras están separadas por un solo espacio,
         * recuerda trim).
         * – La frase al revés.
         * – Si es un palíndromo, ignorando los espacios y las mayúsculas.
         * Ejemplos: "Anita lava la tina" da 18 caracteres, 8 vocales, 1 mayúscula, 4
         * palabras, "anit al aval atinA" y es palíndromo. "Programar en Java" da 17, 6,
         * 2, 3, "avaJ ne ramargorP" y no es palíndromo.
         * Pista: recorre el String con un for y frase.charAt(i). Para el palíndromo,
         * construye antes una versión sin espacios y en minúsculas con replace(" ", "")
         * y toLowerCase().
         */
        Scanner sc = new Scanner(System.in);
        System.out.print("Escribe una frase: ");
        String frase = sc.nextLine();

        int vocales = 0;
        int mayusculas = 0;
        String alReves = "";
        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);
            char minuscula = Character.toLowerCase(c);
            if (minuscula == 'a' || minuscula == 'e' || minuscula == 'i'
                    || minuscula == 'o' || minuscula == 'u')
                vocales++;
            if (c >= 'A' && c <= 'Z')
                mayusculas++;
            alReves = c + alReves;
        }

        String fraseLimpia = frase.trim();
        int palabras = 0;
        if (fraseLimpia.length() > 0) {
            palabras = 1;
            for (int i = 0; i < fraseLimpia.length(); i++) {
                if (fraseLimpia.charAt(i) == ' ')
                    palabras++;
            }
        }

        String sinEspacios = frase.replace(" ", "").toLowerCase();
        String sinEspaciosAlReves = "";
        for (int i = 0; i < sinEspacios.length(); i++) {
            sinEspaciosAlReves = sinEspacios.charAt(i) + sinEspaciosAlReves;
        }

        System.out.println("Caracteres: " + frase.length());
        System.out.println("Vocales: " + vocales);
        System.out.println("Mayúsculas: " + mayusculas);
        System.out.println("Palabras: " + palabras);
        System.out.println("Al revés: " + alReves);
        if (sinEspacios.equals(sinEspaciosAlReves))
            System.out.println("Es palíndromo");
        else
            System.out.println("No es palíndromo");
        sc.close();
    }
}
