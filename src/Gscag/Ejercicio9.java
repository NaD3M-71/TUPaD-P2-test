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
public class Ejercicio9 {
    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in); 
        System.out.print("Ingresa tu nombre: "); 
        //String nombre = scanner.nextInt(); // ERROR 
        // El error era que estabamos usando un metodo de nextInt cuando lo que queriamos ingresa era un String
        String nombre = scanner.nextLine(); // metodo correcto nextLine()
        System.out.println("Hola, " + nombre); 
        
        
    }
}
