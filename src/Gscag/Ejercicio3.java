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
public class Ejercicio3 {
    public static void main(String[] args) {
         
        Scanner sc = new Scanner(System.in);
        String nombre;
        int edad;
        System.out.println("Ingresa tu Nombre: ");
        nombre = sc.nextLine();
        System.out.println("Ingresa tu Edad: ");
        edad= sc.nextInt();

        System.out.println(nombre);
        System.out.println(edad);
    }
}
