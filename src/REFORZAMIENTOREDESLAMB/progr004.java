/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package REFORZAMIENTOREDESLAMB;
//Diseña un método llamada analizar (int num) que muestre
//Mostrar par o impar. Positivo, negativo o neutro. Primo o no primo.

import java.util.Scanner;

public class progr004 {

    public static void main(String[] args) {
        inicio();
    }

    public static void inicio() {
        Scanner sc = new Scanner(System.in);
        int num;

        System.out.println("Ingresa un número: ");
        num = Integer.parseInt(sc.nextLine());

        analizar(num);

        sc.close();
    }

    public static void analizar(int num) {
        int a = 0;
        
        //Mostrar par ó impar
        if (num % 2 == 0) {
            System.out.println("Par");
        } else {
            System.out.println("Impar");
        }
        // verificar si + - =
        if (num < 0) {
            System.out.println("Negativo");
        } else if (num < 0) {
            System.out.println("Positivo");
        } else {
            System.out.println("Neutro");
        }
        //Primo o no primo
        for (int i = 1; i <= num && a <= 2; i++) {
            if (num%1==0) {
                a++;
            }
            if (a==2) {
                System.out.println("Es primo");
            } else {
                System.out.println("No es primo");
            }
        }
    }
}
