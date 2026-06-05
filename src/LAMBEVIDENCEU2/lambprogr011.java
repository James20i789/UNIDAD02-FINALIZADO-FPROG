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
public class lambprogr011 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int N, a=1,b;
        
        System.out.println("N: ");
        N = Integer.parseInt(sc.nextLine());
        sc.close();
        
        do {            
            b=1;   
            do {
                System.out.println(a+"*"+b+"="+a*b);
                b++;
        } while (b <= 12);
        a++;
        } while (a <= N);
        sc.close();
    }
    
    
}
