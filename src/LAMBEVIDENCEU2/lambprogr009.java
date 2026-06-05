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
public class lambprogr009 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Hallar la sumatoria de S = 1+2+3+4+....+100.
        Scanner sc = new Scanner(System.in);
        int suma = 0;
        for (int i = 1; i <=100; i++) {
            suma = suma + i;
        }
            System.out.println("La sumatoria de 1 a 100 es: "+suma);
        }
        

}
