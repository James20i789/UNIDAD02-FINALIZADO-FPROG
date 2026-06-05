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
public class progr00411 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // SERIE DE FIBONACCI
        Scanner sc = new Scanner(System.in);
        int a = 0, b = 1, c, N;
        
        System.out.println("Dato de entrada");
        System.out.print("Ingresar el valor de N: ");
        N = Integer.parseInt(sc.nextLine());
        
        System.out.println("Dato de Salida");
        while (a <= N) {
            System.out.print(a + " ");
            c = a + b;
            a = b;
            b = c;
        }
        sc.close();
    }

}
