package unidad2;

import java.util.Scanner;

public class videojuego {
    public static void main(String[] args) {

        /**
         * Enunciado: En un videojuego, cada personaje tiene un elemento: fuego, agua,
         * planta o eléctrico. Escribe un programa que lea el elemento del atacante, el
         * del defensor y el daño base del ataque (entero de 1 a 100), y calcule el daño
         * final con estas reglas:
         * – Fuego es fuerte contra planta; agua es fuerte contra fuego; planta es
         * fuerte contra agua; eléctrico es fuerte contra agua.
         * – Ataque fuerte: el daño se multiplica por 2. Ataque débil (el defensor es
         * fuerte contra el atacante): el daño se multiplica por 0,5. Cualquier otro
         * caso: daño normal.
         * – Si los dos elementos son iguales, el daño se reduce a la mitad y se muestra
         * "Mismo elemento".
         * – Si el daño final es 100 o más, se muestra "¡K.O.!".
         * Los elementos se escriben como texto y deben admitir mayúsculas o minúsculas.
         * Si algún elemento no existe, se muestra un error.
         * Ejemplo: fuego contra planta con daño 40 da 80.
         */
        Scanner sc = new Scanner(System.in);
        System.out.print("Escribe el elemento del atacante: ");
        String atacante = sc.nextLine().toLowerCase();
        System.out.print("Escribe el elemento del defensor: ");
        String defensor = sc.nextLine().toLowerCase();
        System.out.print("Escribe el daño base (1-100): ");
        int danioBase = Integer.parseInt(sc.nextLine());

        boolean atacanteValido = atacante.equals("fuego") || atacante.equals("agua")
                || atacante.equals("planta") || atacante.equals("electrico");
        boolean defensorValido = defensor.equals("fuego") || defensor.equals("agua")
                || defensor.equals("planta") || defensor.equals("electrico");

        if (!atacanteValido || !defensorValido)
            System.out.println("Error: alguno de los elementos no existe");
        else if (danioBase < 1 || danioBase > 100)
            System.out.println("Error: el daño base debe estar entre 1 y 100");
        else {
            boolean fuerte = (atacante.equals("fuego") && defensor.equals("planta"))
                    || (atacante.equals("agua") && defensor.equals("fuego"))
                    || (atacante.equals("planta") && defensor.equals("agua"))
                    || (atacante.equals("electrico") && defensor.equals("agua"));
            boolean debil = (defensor.equals("fuego") && atacante.equals("planta"))
                    || (defensor.equals("agua") && atacante.equals("fuego"))
                    || (defensor.equals("planta") && atacante.equals("agua"))
                    || (defensor.equals("electrico") && atacante.equals("agua"));

            double danioFinal = danioBase;
            if (atacante.equals(defensor)) {
                danioFinal = danioBase * 0.5;
                System.out.println("Mismo elemento");
            } else if (fuerte)
                danioFinal = danioBase * 2;
            else if (debil)
                danioFinal = danioBase * 0.5;

            if (danioFinal % 1 == 0)
                System.out.println("Daño final: " + (int) danioFinal);
            else
                System.out.println("Daño final: " + danioFinal);

            if (danioFinal >= 100)
                System.out.println("¡K.O.!");
        }
        sc.close();
    }
}