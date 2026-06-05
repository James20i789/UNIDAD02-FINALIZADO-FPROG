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
    public class PROGR001EVALUACIÓN {

        /**
         * @param args the command line arguments
         */
        public static void main(String[] args) {
            // TODO code application logic here
            Scanner sc = new Scanner(System.in);
           
            System.out.print("Ingrese un número entero: ");
            int numero = sc.nextInt();

            if (numero <= 0) {
                System.out.println("Datos de entrada");
                System.out.println("ingrese un número:");
                sc.close();
            }
            int contador = 0;
            int temp = numero;
            while (temp > 0) {
                temp = temp / 10; 
                contador++;
            }
            System.out.println("Datos de salida");
            System.out.println("El número " + numero + " tiene " + contador + " dígitos.");
            sc.close();
        }

    }
