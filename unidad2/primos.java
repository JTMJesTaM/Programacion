package unidad2;

import java.util.Scanner;

public class primos {
    public static void main(String[] args) {

        /**
         * Enunciado: Escribe un programa que lea un número entero N mayor que 1 (repite
         * la pregunta si no lo es) y muestre todos los números primos desde 2 hasta N,
         * además de cuántos son y cuánto suman. Un número es primo si solo es divisible
         * por 1 y por sí mismo.
         * Ejemplo con N = 20: 2 3 5 7 11 13 17 19, cantidad 8, suma 77.
         * Pista: para cada candidato, un bucle interior prueba los divisores desde 2
         * hasta el candidato menos 1; una bandera esPrimo empieza en true y pasa a
         * false
         * si algún divisor lo divide.
         */
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.print("Escribe un número mayor que 1: ");
            n = Integer.parseInt(sc.nextLine());
        } while (n <= 1);

        int cantidad = 0;
        int suma = 0;
        System.out.print("Números primos: ");
        for (int candidato = 2; candidato <= n; candidato++) {
            boolean esPrimo = true;
            for (int divisor = 2; divisor < candidato; divisor++) {
                if (candidato % divisor == 0)
                    esPrimo = false;
            }
            if (esPrimo) {
                System.out.print(candidato + " ");
                cantidad++;
                suma += candidato;
            }
        }
        System.out.println();
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Suma: " + suma);
        sc.close();
    }
}
