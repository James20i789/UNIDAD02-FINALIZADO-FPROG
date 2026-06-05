/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package REFORZAMIENTOREDESLAMB;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ProgrEstructural0101 {
    //INGRESA 5 NOTAS. CALCULA EL PROMEDIO Y DECIR SI ESTÁ APROBADO O NO. FOR + IF - ELSE
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double sumOfNotes = 0;
        int numberOfNotes; 
        

        System.out.println("DATOS DE ENTRADA");
        System.out.println("¿Cuántas notas quieres poner a multiplicar?");
        numberOfNotes = sc.nextInt();
        for (int i = 1; i <= numberOfNotes; i++) {
            System.out.print("Ingresa la nota " + i + ": ");
            double note = sc.nextDouble();
            sumOfNotes += note; 
        }

        // Calcular el promedio
        double average = sumOfNotes / numberOfNotes;

        if (average > 13) {
            System.out.println("DATOS DE SALIDA");
            System.out.println("¡Aprobado! Tu promedio final es: " + average);
        } else {
            System.out.println("DATOS DE SALIDA");
            System.out.println("Desaprobado. Tu promedio final es: " + average);
        }

        sc.close(); 
    }
}
