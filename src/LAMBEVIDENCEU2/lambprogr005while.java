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
public class lambprogr005while {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Mostrar números de 5 en 5: 5,10, 15 ......, 100
        Scanner sc = new Scanner(System.in);
        int num = 5, N;
        
        System.out.println("Datos de entrADA");
        System.out.println("Ingresa número del orden quintuplo: ");
        N = Integer.parseInt(sc.nextLine());
        
        while (num<=100) {
            System.out.println("Datos de salida");
            System.out.println(num+ " ");
            num = num+5;
            sc.close();
    }
        sc.close();
    }
}