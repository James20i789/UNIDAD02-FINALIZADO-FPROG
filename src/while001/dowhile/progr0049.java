/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package while001.dowhile;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class progr0049 {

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
            N++;
        } while (N<=100);
    }
    
}
