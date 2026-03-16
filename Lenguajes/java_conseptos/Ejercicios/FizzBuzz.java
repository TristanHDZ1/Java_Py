package java_conseptos.Ejercicios;

import java.util.Scanner;

/* Crea un programa que pida un número al usuario y muestre:
"Fizz" si es divisible entre 3
"Buzz" si es divisible entre 5
"FizzBuzz" si es divisible entre 3 y entre 5
El número mismo si no cumple ninguna condición


Entrada: 15  →  Salida: FizzBuzz
Entrada: 9   →  Salida: Fizz
Entrada: 10  →  Salida: Buzz
Entrada: 7   →  Salida: 7 */

public class FizzBuzz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa un numero del 1 al 100:");
        int numero = scanner.nextInt();

        if (numero % 3 == 0 && numero % 5 == 0) {
            System.out.println("FizzBuzz");
        } else if (numero % 3 == 0) {
            System.out.println("Fizz");
        } else if (numero % 5 == 0) {
            System.out.println("Buzz");
        } else {
            System.out.println("El numero que ingresaste no es multiplo de 3 y de 5");
        }
        scanner.close();

    }

}
