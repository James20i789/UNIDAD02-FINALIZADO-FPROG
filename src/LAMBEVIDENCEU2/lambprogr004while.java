/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package LAMBEVIDENCEU2;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class lambprogr004while {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Mostrar números: 1, 3, 5, 7 .... 99 es decir los numero impares.
        Scanner sc = new Scanner(System.in);
        int num = 1, N;

        System.out.println("Datos de entrADA");
        System.out.println("Ingresa el número del orden impar: ");
        N = Integer.parseInt(sc.nextLine());

        while (num <= 99) {
            System.out.println("Datos de salida");
            System.out.println(num + " ");
            num = num + 2;
            sc.close();
        }
        sc.close();
    }
}
