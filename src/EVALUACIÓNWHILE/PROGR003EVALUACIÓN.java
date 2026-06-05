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
public class PROGR003EVALUACIÓN {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Datos de entrada");
        System.out.println("Ingresar un número: ");
        int numero = sc.nextInt();
        int invert = 0;
        int a = numero;

        while (a != 0) {
            int digito = a % 10;
            invert = invert * 10 + digito;
            a = a / 10;
        }
        System.out.println("Datos de salida");
        System.out.println("El número invertido es: " + invert);
    }

}
