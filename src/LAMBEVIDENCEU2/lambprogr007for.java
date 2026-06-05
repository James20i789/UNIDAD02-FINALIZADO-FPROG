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
public class lambprogr007for {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Generar la tabla de multiplicar de dicho número
        Scanner sc = new Scanner(System.in);
        int N;

        System.out.println("Ingresa un número a la tabla de multiplicar: ");
        N = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <=12; i++) {
            System.out.println(N + "x" + i + "=" + (N * i));

        }
        sc.close();
    }

}
