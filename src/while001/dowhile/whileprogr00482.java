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
public class whileprogr00482 {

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
        
        do {
            a = 1;
        do {            
            System.out.println(a + "*" + a + " = " + a * a);
            a ++;
        } while (a<=12);
        a ++;
        } while (a<=N);              
}
    }
