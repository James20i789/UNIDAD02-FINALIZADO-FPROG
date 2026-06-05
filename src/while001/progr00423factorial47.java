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
public class progr00423factorial47 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int N, F = 1;

        System.out.print("Datos de entrada");
        System.out.print("N = ");
        N = Integer.parseInt(sc.nextLine());
        System.out.print("F = ");
        F = Integer.parseInt(sc.nextLine());

        while (N >= 1) {
            F = F * N;
            System.out.print(N + " x ");
            if (N > 1) {
                System.out.print(N + "x");
            } else {
                System.out.print(N + "x");
            }
            N--;
        }
        System.out.print("\nF = " + F);
        sc.close();
    }

}
