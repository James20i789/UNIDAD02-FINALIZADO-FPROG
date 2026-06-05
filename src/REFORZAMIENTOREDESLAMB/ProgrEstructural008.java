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
public class ProgrEstructural008 {
    //Mostrar la tabla de multiplicar de un número ingresado. FOR
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int N;
        System.out.print("N = ");
        N = Integer.parseInt(teclado.nextLine());
        teclado.close();
        for (int a = 1; a <= N; a++) {
            for (int b = 1; b <= 12; b++) {
                System.out.println(a + "*" + b + " = " + a * b);
            }
        }
    }
}
