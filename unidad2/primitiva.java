package unidad2;

import java.util.Scanner;

public class primitiva {
    public static void main(String[] args) {

        /**
         * Enunciado: Simula un sorteo de la lotería primitiva.
         * – El programa genera 6 números aleatorios distintos entre 1 y 49 y los
         * guarda en un array. Para evitar repetidos, cada número nuevo se compara con
         * los anteriores y se vuelve a sacar si ya existe.
         * – El jugador introduce sus 6 números, también en un array, validando que
         * estén entre 1 y 49 y que no se repitan.
         * – Con dos bucles anidados se cuentan los aciertos.
         * – Se muestra la cantidad de números premiados y un mensaje según el
         * resultado: 6 aciertos "¡Premio gordo!", 5 "Segunda categoría", 4 "Tercera
         * categoría", 3 "Reintegro" y menos de 3 "Sin premio".
         * Para depurar, durante las pruebas se puede mostrar también la combinación
         * ganadora.
         */
        Scanner sc = new Scanner(System.in);
        int[] ganadora = new int[6];
        int[] jugador = new int[6];

        // Generar los 6 números ganadores sin repetir
        for (int i = 0; i < ganadora.length; i++) {
            boolean repetido;
            do {
                ganadora[i] = (int) (Math.random() * 49) + 1;
                repetido = false;
                for (int j = 0; j < i; j++) {
                    if (ganadora[j] == ganadora[i])
                        repetido = true;
                }
            } while (repetido);
        }

        // Pedir los 6 números del jugador, validando rango y repetidos
        for (int i = 0; i < jugador.length; i++) {
            boolean valido;
            do {
                valido = true;
                System.out.print("Escribe el número " + (i + 1) + " (1-49): ");
                jugador[i] = Integer.parseInt(sc.nextLine());
                if (jugador[i] < 1 || jugador[i] > 49) {
                    System.out.println("El número debe estar entre 1 y 49");
                    valido = false;
                } else {
                    for (int j = 0; j < i; j++) {
                        if (jugador[j] == jugador[i]) {
                            System.out.println("Ya has escrito ese número");
                            valido = false;
                        }
                    }
                }
            } while (!valido);
        }

        // Contar aciertos con dos bucles anidados
        int aciertos = 0;
        for (int i = 0; i < jugador.length; i++) {
            for (int j = 0; j < ganadora.length; j++) {
                if (jugador[i] == ganadora[j])
                    aciertos++;
            }
        }

        // Combinación ganadora (para depurar)
        System.out.print("Combinación ganadora: ");
        for (int i = 0; i < ganadora.length; i++) {
            System.out.print(ganadora[i] + " ");
        }
        System.out.println();

        System.out.println("Aciertos: " + aciertos);
        if (aciertos == 6)
            System.out.println("¡Premio gordo!");
        else if (aciertos == 5)
            System.out.println("Segunda categoría");
        else if (aciertos == 4)
            System.out.println("Tercera categoría");
        else if (aciertos == 3)
            System.out.println("Reintegro");
        else
            System.out.println("Sin premio");
        sc.close();
    }
}