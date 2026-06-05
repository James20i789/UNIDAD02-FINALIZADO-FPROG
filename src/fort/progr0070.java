/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fort;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class progr0070 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        String N; 
        int suma = 0;
        
        System.out.println("Ingresa un número");
        N = sc.nextLine();
        
        for (int i = 0; i < N.length(); i++) {
            System.out.println("Longitud: "+N.length());
            suma +=N.charAt(i)- 0;       
        }
        System.out.println("suma"+suma);
        }
        
    }
                
        
        
    
