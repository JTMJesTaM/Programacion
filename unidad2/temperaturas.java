package unidad2;

import java.util.Scanner;

public class temperaturas {
    public static void main(String[] args) {

        /**
         * Enunciado: Declara un array de 7 temperaturas, una por día de la semana
         * (lunes a domingo), y un segundo array con los nombres de los días. Pide las
         * temperaturas por teclado (o usa estas: 24.5, 26.0, 31.2, 29.8, 33.0, 28.4,
         * 25.1) y muestra:
         * – La temperatura media de la semana.
         * – El día más caluroso y el más frío, con su temperatura.
         * – Qué días estuvieron por encima de la media.
         * – Cuántos días superaron los 30 grados.
         * Con los datos de ejemplo: media 28,29; máxima el viernes (33.0); mínima el
         * lunes (24.5); por encima de la media el miércoles, jueves, viernes y sábado;
         * 2 días con más de 30 grados.
         * Pista: guarda la posición del máximo y del mínimo, no solo el valor, para
         * poder sacar el nombre del día.
         */
        Scanner sc = new Scanner(System.in);
        double[] temperaturas = new double[7];
        String[] dias = { "lunes", "martes", "miércoles", "jueves", "viernes", "sábado", "domingo" };

        for (int i = 0; i < temperaturas.length; i++) {
            System.out.print("Escribe la temperatura del " + dias[i] + ": ");
            temperaturas[i] = Double.parseDouble(sc.nextLine());
        }

        double suma = 0;
        int posMax = 0;
        int posMin = 0;
        int mas30 = 0;
        for (int i = 0; i < temperaturas.length; i++) {
            suma += temperaturas[i];
            if (temperaturas[i] > temperaturas[posMax])
                posMax = i;
            if (temperaturas[i] < temperaturas[posMin])
                posMin = i;
            if (temperaturas[i] > 30)
                mas30++;
        }
        double media = suma / temperaturas.length;

        System.out.printf("Temperatura media: %.2f%n", media);
        System.out.println("Día más caluroso: " + dias[posMax] + " (" + temperaturas[posMax] + ")");
        System.out.println("Día más frío: " + dias[posMin] + " (" + temperaturas[posMin] + ")");
        System.out.print("Días por encima de la media: ");
        for (int i = 0; i < temperaturas.length; i++) {
            if (temperaturas[i] > media)
                System.out.print(dias[i] + " ");
        }
        System.out.println();
        System.out.println("Días con más de 30 grados: " + mas30);
        sc.close();
    }
}
