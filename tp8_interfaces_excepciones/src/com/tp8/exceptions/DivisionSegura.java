package com.tp8.exceptions;

import java.util.Scanner;

public class DivisionSegura {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ingrese numerador: ");
            int a = sc.nextInt();

            System.out.print("Ingrese denominador: ");
            int b = sc.nextInt();

            double resultado = (double) a / b; // ← SOLUCIÓN
            System.out.println("Resultado: " + resultado);

        } catch (ArithmeticException e) {
            System.out.println("Error: no se puede dividir por cero.");
        }
    }
}
