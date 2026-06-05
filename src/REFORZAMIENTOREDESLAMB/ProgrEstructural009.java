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
public class ProgrEstructural009 {
    //PEDIR LA EDAD Y DECIR SI ES MAYOR O MENOR DE EDAD. IF - ELSE
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int edad;
        System.out.println("DATOS DE ENTRADA: ");
        System.out.print("EDAD: ");
        edad = Integer.parseInt(sc.nextLine());
        if (edad >= 18) {
            System.out.println("DATOS DE SALIDA: ");
            System.out.println("Mayor de edad");
        } else {
            System.out.println("DATOS DE SALIDA: ");
            System.out.println("Menor de edad");
        }
    }
}

