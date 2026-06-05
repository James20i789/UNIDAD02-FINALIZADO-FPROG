/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package REFORZAMIENTOREDESLAMB;

import java.util.Scanner;

/**
 *
 * @author James Rios
 */
public class ProgrEstructural002 {
    //Pedir un número e indicar, si es par o impar. IF - ELSE
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int numero;
        
        //DATOS DE ENTRADA
        System.out.println("DATOS DE ENTRADA");
        System.out.println("INGRESAME UN NUMERO ENTERO");
        numero = sc.nextInt();

        if (numero % 2 == 0) {
            System.out.println("DATOS DE SALIDA");
            System.out.println("El numero " + numero + " es par: ");
        } else {
            System.out.println("DATOS DE SALIDA");
            System.out.println("El numero" + numero + " es impar: ");
        }
        sc.close();
    }

}