/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gscag;

import java.util.Scanner;

/**
 *
 * @author giuli
 */
public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ingreso de datos
        System.out.print("Ingrese el primer número entero: ");
        int num1 = sc.nextInt();
        System.out.print("Ingrese el segundo número entero: ");
        int num2 = sc.nextInt();

        // Casting para forzar a double y obtener decimales
        double resultado = (double) num1 / num2;
        System.out.println("Resultado de la división con decimales: " + resultado);
    }
}
