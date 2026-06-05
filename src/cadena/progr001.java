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
public class progr001 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        String cadena;
        
        System.out.println("Datos de entrada");
        System.out.println("Ingrese un dato sobre manejo de cadenas");
        System.out.print("Leer Cadena con nextLine(): ");
        cadena = sc.nextLine();

        System.out.println("Valor inicial: " + cadena);
        System.out.println("ToUpperCase: " + cadena.toUpperCase());
        System.out.println("ToLowerCase: " + cadena.toLowerCase());

        System.out.println("Quitar espacios con trim" + cadena.trim());
        System.out.println("subcadena con substring(int): " + cadena.substring(7));
        System.out.println("subcadena con substring(int,int): " + cadena.substring(2, 10));
        System.out.println("Amplitud de la candena: " + cadena.length());
        System.out.println("Extraer letra: " + cadena.charAt(0));
        System.out.println("Extraer letra: " + cadena.charAt(1));
        System.out.println("Extraer letra: " + cadena.charAt(2));
        System.out.println("Extraer letra: " + cadena.charAt(3));
        System.out.println("Extraer letra: " + cadena.charAt(4));
        System.out.println("Extraer letra: " + cadena.charAt(5));
        System.out.println("Extraer letra: " + cadena.charAt(6));
        System.out.println("Extraer letra: " + cadena.charAt(7));
        System.out.println("Extraer letra: " + cadena.charAt(8));
        System.out.println("Last Letter: " + cadena.charAt(cadena.length () - 1));
    }
    

}
