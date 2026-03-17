package java_conseptos.Ejercicios;
/* Pide al usuario 3 números y muestra cuál es el mayor.
Entrada: 5, 9, 3   →  Salida: "El número mayor es: 9"
Entrada: 7, 7, 2   →  Salida: "El número mayor es: 7" */

import java.util.Scanner;

public class mayorTresNumeros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Vamos a introducir 3 numeros y averiguar cual es el mayor\nDame tu primer numero :");
        int numero1 = scanner.nextInt();
        System.out.println("Dame tu segundo numero: ");
        int numero2 = scanner.nextInt();
        System.out.println("Dame tu tercer numero: ");
        int numero3 = scanner.nextInt();

        if (numero1 >= numero2 && numero1 >= numero3) {
            System.out.println("El numero mayor es: " + numero1);
        } else if (numero2 >= numero1 && numero2 >= numero3) {
            System.out.println("El numero mayor es: " + numero2);
        } else {
            System.out.println("El numero mayor es: " + numero3);
        }

        scanner.close();
    }

}
