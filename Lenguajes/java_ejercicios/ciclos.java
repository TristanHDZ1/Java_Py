package java_ejercicios;

import java.util.Scanner;

public class ciclos {

    /*
     * Vamos a emepzar con ciclos condicionales
     * Que es un cliclo ?
     * 
     * Ciclo If/else
     * if (condicion) código si la condición es TRUE
     * else código si la condición es FALSE
     */

    public static void main(String[] args) {
        int calificacion = 60;

        if (calificacion >= 90) {
            System.out.println("Calificacion : A");
        } else if (calificacion >= 80) {
            System.out.println("Calificacion : B");
        } else if (calificacion >= 70) {
            System.out.println("Calificacion : C");
        } else {
            System.out.println("Calificacion : F - Reprobado");
        }

        System.out.println("\n=================== SWITCH ===========================\n");
        // Cuando tenemos muchos if anidados se puede usar el Switch

        String dia = "Sabado";
        switch (dia) {
            case "Lunes":
                System.out.println("Inicio de semana");
                break;
            case "Viernes":
                System.out.println("Viernes de Party");
                break;
            case "Sabado":
                System.out.println("Sabado de gloria");

                break;

            case "Domingo":
                System.out.println("Domingo de descanso");
                break;
            default:
                System.out.println("Dia entre semana o el dia no existe chavo");
                break;
        }

        /*
         * Un tema importante en estos cliclos son los operadores logicos
         * && AND
         * || OR
         * ! NOT
         */

        System.out.println("\n=================== OPERADORES LOGICOS ===========================\n");
        int edad = 25;
        boolean tiene_id = true;

        if (edad >= 18 && tiene_id) {
            System.out.println("Puedes entrar a la fiesta");
        } else {
            System.out.println("No puedes entrar a la fiesta");
        }

        System.out.println("\n=================== EJERCICIO ===========================\n");
        Scanner scanner = new Scanner(System.in);
        System.out.println("======== Verificador de Acceso ========");

        System.out.print("Ingresa tu edad: ");
        int edad1 = scanner.nextInt();

        System.out.print("¿Tienes identificación? (si/no): ");
        String tieneId = scanner.next();

        if (edad1 >= 18 && tieneId.equals("si")) {
            System.out.println("Acceso permitido");
        } else if (edad1 >= 18 && tieneId.equals("no")) {
            System.out.println("Eres mayor de edad pero necesitas identificación");
        } else {
            System.out.println("Acceso denegado, eres menor de edad");
        }

        scanner.close();

    }

}
