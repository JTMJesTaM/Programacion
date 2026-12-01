package unidad2;

import java.util.Scanner;

public class ahorcado {
    public static void main(String[] args) {

        /**
         * Enunciado: Programa el juego del ahorcado con una palabra secreta guardada
         * en una variable (por ejemplo, "programar").
         * – Usa un array de char para el progreso, con un _ por cada letra aún sin
         * descubrir.
         * – El jugador tiene 6 vidas. En cada turno se muestra el progreso y las
         * vidas, y se pide una letra.
         * – Si la letra está en la palabra, se descubren todas sus apariciones. Si no
         * está, se pierde una vida.
         * – El juego termina cuando se descubre la palabra (gana) o se acaban las
         * vidas (pierde, mostrando la palabra).
         * – Mejora opcional: si el jugador repite una letra, se avisa y no se pierde
         * vida.
         * Ejemplo de turno: _ r o _ r _ _ _ r Vidas: 5.
         */
        Scanner sc = new Scanner(System.in);
        String palabra = "programar";
        char[] progreso = new char[palabra.length()];
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }
        int vidas = 6;
        String usadas = "";
        boolean ganado = false;

        while (vidas > 0 && !ganado) {
            for (int i = 0; i < progreso.length; i++) {
                System.out.print(progreso[i] + " ");
            }
            System.out.println("  Vidas: " + vidas);
            System.out.print("Escribe una letra: ");
            char letra = sc.nextLine().toLowerCase().charAt(0);

            if (usadas.indexOf(letra) != -1) {
                System.out.println("Ya has dicho esa letra");
            } else {
                usadas += letra;
                boolean acierto = false;
                for (int i = 0; i < palabra.length(); i++) {
                    if (palabra.charAt(i) == letra) {
                        progreso[i] = letra;
                        acierto = true;
                    }
                }
                if (!acierto) {
                    vidas--;
                    System.out.println("La letra no está en la palabra");
                }
            }

            ganado = true;
            for (int i = 0; i < progreso.length; i++) {
                if (progreso[i] == '_')
                    ganado = false;
            }
        }

        if (ganado)
            System.out.println("¡Has ganado! La palabra es " + palabra);
        else
            System.out.println("Has perdido. La palabra era " + palabra);
        sc.close();
    }
}
