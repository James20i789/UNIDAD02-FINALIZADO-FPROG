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
public class whileprogr0048 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int N, a = 1, b;
        
        System.out.print("N = ");
        N = Integer.parseInt(sc.nextLine());
        sc.close();
        
        while (a <= N) {
            b = 1;
            while (b <= 13) {
                System.out.println(a + "*" + b + " = " + a * b);
                b++;
            }
            a++;
        }
}
    
   } 
