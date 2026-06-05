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
public class progr003242 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int num = 2, N;
        
        System.out.println("Datos de entrADA");
        System.out.println("Ingresa el número limite: ");
        N = Integer.parseInt(sc.nextLine());
        
        while (num<=100) {
            System.out.println("Datos de salida");
            System.out.println(num+ " ");
            num = num+2;
            sc.close();
    }
    
}
    }
