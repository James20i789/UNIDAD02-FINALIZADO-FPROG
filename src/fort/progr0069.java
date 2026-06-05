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
public class progr0069 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int N;

        System.out.println("Ingresa un número");
        N = Integer.parseInt(sc.nextLine());

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= N; j += 15) {
                System.out.println(i);
            }

        }
    }

}
