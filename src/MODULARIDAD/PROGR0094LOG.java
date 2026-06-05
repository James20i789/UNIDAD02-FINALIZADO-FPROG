/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MODULARIDAD;


import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class PROGR0094LOG {

        private static Object sc;

        public static void analizar(int num) {
        int a = 0;

        if (num % 2 == 0) {
            System.out.println("Par");
        } else {
            System.out.println("Impar");
        }
        if (num < 0) {
            System.out.println("Negativo");
        } else {
            if (num > 0) {
                System.out.println("Positivo");
            } else {
                System.out.println("Neutro");
            }
        }
        for (int i = 1; i <= num && a <= 2; i++) {
            if (num % i == 0) {
                a++;
            }
        }
        if (a <= 2) {
            System.out.println("Primo");
        } else {
            System.out.println("No es Primo");
        }
    }

    public static void inicio() {
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.print("Numero: ");
        num = Integer.parseInt(sc.nextLine());
        analizar(num);
        sc.close();
        }
    
    public static void main(String[] args) {
        inicio();
    }
}
    
    

