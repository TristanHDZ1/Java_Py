package java_conseptos;

public class bucles {
    public static void main(String[] args) {
        // EL for tiene la siguinte estructura:
        // (inicio; condicion ; incremento)
        for (int i = 0; i < 5; i++) {
            System.out.println(i);
        }

        // Del 1 al 5
        System.out.println("======== separacion ========");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        System.out.println("======== separacion ========");
        // Del 0 al 10 de 2 en 2
        for (int i = 0; i <= 10; i += 2) {
            System.out.println(i);

        }

        /*
         * En Java el for tiene 3 partes separadas por ;:
         * int i = 0 → valor inicial
         * i < 5 → condición para continuar
         * i++ → qué pasa al final de cada vuelta (i++ significa i = i + 1)
         */

        System.out.println("======== Ciclos While ========");
        /*
         * A diferencia del ciclo for el ciclo while
         * se usa cuando un bucle debe correwr hasta que algo cambie ,
         * no con un numero fijo de veces
         */

        int contador = 1;
        while (contador <= 5) {
            System.out.println(contador);
            contador++; // contador = contador + 1
        }

        System.out.println("El error mas comun de while es el bucle infinito");

        // Seria este
        /*
         * while (contador <= 5) {
         * System.out.println(contador);
         * // no se pone el contador++ y esto corre siempre
         * }
         */

    }

}
