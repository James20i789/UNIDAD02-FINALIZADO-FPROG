/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package while001;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class progr0042 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int N, num = 1;
        
        System.out.println("Datos de entrada");
        System.out.println("Ingresa el número que te pide el tablero: ");
        N = Integer.parseInt(sc.nextLine());
        
        while (num <= 12) {            
            System.out.println("Datos de salida");
            System.out.println(N + "*"+num + "-"+N*num);
        num ++;
        }
    }
    
}
