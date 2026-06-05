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
public class lambprogr008 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Generar la secuencia, para demostrar su situación creciente y decreciente
        Scanner sc = new Scanner(System.in);
        int N;
        int N2 = 1;
        System.out.println("N: ");
        N=Integer.parseInt(sc.nextLine());
        for (;N>=1; N--) {
            System.out.println(N+"\t"+N2);
            N2++;
        }
        
        
    }
    
}
