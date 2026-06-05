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
public class lambprogr0081 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresar un número");
        double num=1, N;
        
        System.out.println("N");
        N = Integer.parseInt(sc.nextLine());
        do {
            System.out.println("Cuadrado de " + num + "=" + Math.pow(num, 2));
            num ++;
        } while (num<=N);
    }

}
