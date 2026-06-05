/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EVALUACIÓNWHILE;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class PROGR002EVALUACION {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        System.out.println("DATOS DE ENTRADA");
        System.out.print("Ingresa el número límite: ");
        int numLimite = sc.nextInt();

        int sumaPares = 0;
        for (int numero = 2; numero <= numLimite; numero += 2) {
            sumaPares += numero;
        }
        
        System.out.println("DATOS DE SALIDA");
        System.out.println("La suma de los cien primeros números pares hasta " + numLimite + " es: " + sumaPares);
        sc.close();
    }
    
}
