package java_ejercicios;

import java.util.Scanner;

public class Principios {
    public static void main(String[] args) {
        System.out.print("\nHello word\n");

        // variables
        // En java se definen los tipos de datos desde el comienzo
        String nombre = "Javier";
        int edad = 22;
        float altura = 1.75f;
        float peso = 83f;
        System.out.println(
                "Mi nombre es " + nombre + " tengo " + edad + " años , mido " + altura + " y peso " + peso + " kg.");

        System.out.println("=================== Ejercicio ================");

        String nombreEjercio = "Tristan Javier Cruz Hernandez";
        int edadEjercicio = 22;
        double alturaEjercicio = 1.75;
        boolean mascotaEjercicio = true;
        String colorFav = "Verde";

        System.out.println("Mi nombre es: " + nombreEjercio);
        System.out.println("Tengo: " + edadEjercicio + " años de edad");
        System.out.println("Mido: " + alturaEjercicio);
        System.out.println("Tengo mascota: " + (mascotaEjercicio ? "Sí" : "No")); // Buena practica con el operador
                                                                                  // ternario
        System.out.println("Mi color favorito es: " + colorFav);

        System.out.println("\n=================== Operadores Aritméticos ================\n");

        int a = 10;
        int b = 5;

        System.out.println("Suma: " + (a + b));
        System.out.println("Resta: " + (a - b));
        System.out.println("Multiplicación: " + (a * b));
        System.out.println("División: " + (a / b));
        System.out.println("Módulo: " + (a % b));
        System.out.println("Potencia: " + Math.pow(a, b));
        System.out.println("Raiz cuadrada de a: " + Math.sqrt(a));

        System.out.println("\n=================== Operadores Comparacion================\n");

        System.out.println("Mayor que: " + (a > b));
        System.out.println("Menor que: " + (a < b));
        System.out.println("Mayor o igual que: " + (a >= b));
        System.out.println("Menor o igual que: " + (a <= b));
        System.out.println("Igual a: " + (a == b));
        System.out.println("Diferente de: " + (a != b));

        /*
         * Ejercicio: Crea un programa en Python y Java que:
         * Pida al usuario su nombre
         * Pida su año de nacimiento
         * Calcule su edad (puedes usar 2025 como año actual)
         * Muestre un mensaje como:
         * "Hola Tristan, tienes 22 años y en 10 años tendrás 32"
         */

        System.out.println("\n=================== Ejercicio Calculadora Edad ================\n");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese su nombre: ");
        String nombreUsuario = scanner.nextLine();

        System.out.print("Ingrese su año de nacimiento: ");
        int añoNacimiento = scanner.nextInt();

        int edad3 = 2025 - añoNacimiento;

        System.out.println(
                "Hola " + nombreUsuario + ", tienes " + edad3 + " años y en 10 años tendrás " + (edad3 + 10) + ".");
        scanner.close();

    }
}
