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
public class Ejercicio5 {
    public static void main(String[] args) {
         
        Scanner sc = new Scanner(System.in);
        int numero1;
        int numero2;
        int opcion;
        double resultado = 0;
        
        //contexto
        System.out.println("Hola, este programa realiza calculos matematicos simples:\n");
        // presento opciones
        System.out.println("Elija una de las posibles opciones: ");
        System.out.println("1- Suma (A + B)");
        System.out.println("2- Resta (A - B)");
        System.out.println("3- Multiplicación (A * B)");
        System.out.println("4- División (A / B)");
        System.out.println("Ingrese la opcion deseada: ");
        opcion = sc.nextInt();
        
        
        
        System.out.println("Ingrese el numero A: ");
        numero1 = sc.nextInt();
        System.out.println("Ingrese el numero B: ");
        numero2= sc.nextInt();

        if(opcion == 1){
            resultado = numero1 + numero2;
        }
        if(opcion == 2){
            resultado = numero1 / numero2;
        }
        if(opcion == 3){
            resultado = numero1 * numero2;
        }
        if(opcion == 4 && numero2 !=0){
            resultado = numero1 / numero2;
        }
        if (!(opcion >= 1 && opcion <= 4)) {
            System.out.println("Opción no válida");
        }
        
        System.out.println("El resultado de la operacion es: "+ resultado);
        
    }
}
