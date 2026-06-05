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
public class progr003021 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        String Var1, Var2;
        
        System.out.println("Datos de entrada");
        System.out.println("Var 1: ");
        Var1 = sc.nextLine();
        System.out.println("Datos de entrada");
        System.out.println("Var 2: ");
        Var2 = sc.nextLine();
        
        if (Var1.length () == Var2.length ()) {
            System.out.println("Datos de salida");
            System.out.println("Son Iguales");
        } else {
            System.out.println("Datos de salida");
            System.out.println("Son diferentes");
        }
        sc.close();
    }
    
}
