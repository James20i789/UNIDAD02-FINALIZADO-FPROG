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
public class lambprogr001for {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Mostrar números: 1, 2, 3, 4, ... ,100.
        Scanner sc = new Scanner(System.in);
        int N;
        
        System.out.println("Ingresa un  número");
        N = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <=100; i++) {
            System.out.println(i);
        }
        sc.close();
    }
    
}
    
    

