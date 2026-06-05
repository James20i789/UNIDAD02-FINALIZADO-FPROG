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
public class lambprogr003while {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Mostrar números: 2, 4, 6, 8 .... 100 es decir los números pares. While funtion
        Scanner sc = new Scanner(System.in);
        int num = 2, N;
        
        System.out.println("DATOS DE ENTRADA");
        System.out.println("Ingresa el número del orden par: ");
        N = Integer.parseInt(sc.nextLine());
        
        while (num<=100) {
            System.out.println("Datos de salida");
            System.out.println(num+ " ");
            num = num+2;
            sc.close();
    }
        sc.close();
    }
}
