/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MODULARIDAD;

import java.util.Scanner;

/**
 *
 * @author @copyright JK ARS 2025
 */
public class PROGR0092FORLOGICFACTORIAL {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N, a = 1;

        System.out.println("DATOS DE ENTRADA: ");
        System.out.print("Ingrese N: ");

        N = Integer.parseInt(sc.nextLine());

        prob(a, N);

    }

    public static void prob(int a, int N) {
        System.out.print("DATOS DE SALIDA: ");

        while (N >= 1) {
            a = a * N;
            if (N > 1) {
                System.out.print(N + "X");
            } else {
                System.out.print(N + "=");
            }
            N--;
        }
        System.out.println(a);
    }

}
