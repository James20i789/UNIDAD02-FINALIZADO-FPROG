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
public class lambprogr001dowhile {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int N;
        
        System.out.println("Datos de entrada");
        System.out.println("Ingresar un número");
        N = Integer.parseInt(sc.nextLine());
        
        do {            
            System.out.println("Datos de salida");
            System.out.println(N+"");
            N ++;
        } while (N<=100);
        sc.close();
    }
    
}

