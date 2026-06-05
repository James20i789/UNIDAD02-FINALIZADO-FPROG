/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cadena;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class progr00381 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int a, b, temp;
        
        System.out.println("Dstos de entrada");
        System.out.println("Ingresa el valor de a: ");
        a = Integer.parseInt(sc.nextLine());
        System.out.println("Ingresa el valor de b: ");
        b = Integer.parseInt(sc.nextLine());
        
        sc.close();
        if (a>b) {
            temp = a;
            a = b; 
            b = temp;
        }
        System.out.println("[" + a + "," + b + ",]]");
        while (a <= b) {            
            if (a % 2 == 1) {
                System.out.println(a);
            }
            a++; 
        }
    }
    
}
