/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package REFORZAMIENTOREDESLAMB;

import java.util.Scanner;

/**
 *
 * @author James Rios
 */
public class ProgrEstructural001 {
    //Pedir un número e indicar si es positivo, negativo o cero. Con IF - ELSE
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        int numero;

        System.out.println("DATOS DE ENTRADA");
        System.out.println("Ingrese un número entero: ");
        //DATOS DE ENTRADA
        numero = sc.nextInt();

        if (numero > 0) {
            System.out.println("DATOS DE SALIDA");
            System.out.println("El número" + numero + "es positivo: ");
        } else if (numero < 0) {
            System.out.println("DATOS DE SALIDA");
            System.out.println("El numero" + numero + "es negativo: ");
        } else {
            System.out.println("DATOS DE SALIDA");
            System.out.println("El numero es cero");
        }
        sc.close();
    }

}

