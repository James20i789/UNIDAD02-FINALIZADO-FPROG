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
public class lambprogr010 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Hallar el factorial de un número
        Scanner sc = new Scanner(System.in);
        int N, F=1;
        N = Integer.parseInt(sc.nextLine());
        
        do {            
            System.out.print(N+"x");
            F = F * N;
            N--;
        } while (N>=1);
        System.out.print("\nF = "+F);
        sc.close();
    }
   } 

