package java_conseptos.Ejercicios;

import java.util.Scanner;

public class EjerciciosNotas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la nota: ");
        int nota = scanner.nextInt();

        if (nota < 0 || nota > 100) {
            System.out.println("La nota no es valida");
        } else if (nota >= 90 && nota <= 100) {
            System.out.println("Calificacion : A");
        } else if (nota >= 80 && nota <= 89) {
            System.out.println("Calificacion : B");
        } else if (nota >= 70 && nota <= 79) {
            System.out.println("Calificacion : C");
        } else if (nota >= 60 && nota <= 69) {
            System.out.println("Calificacion : D");
        } else {
            System.out.println("Calificacion : F - Reprobado");

        }
        scanner.close();
    }

    // Este code ya esta optimizado

}
