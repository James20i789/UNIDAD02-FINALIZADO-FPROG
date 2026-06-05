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
public class progr00313 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        String var1, var2;
        
        System.out.println("Datos de entrada");
        System.out.print("Var 1: ");
        var1 = sc.nextLine();
        System.out.print("Var 2: ");
        var2 = sc.nextLine();
        
        if (var1.compareTo(var2) < 0) {
            System.out.println("Datos de salida");
            System.out.println(var1 + " Va antes que " + var2);
        } else if (var1.compareTo(var2) > 0) {
            System.out.println("Datos de salida");
            System.out.println(var1 + " Va después que " + var2);
        } else if (var1.compareTo(var2) == 0) {
            System.out.println("Datos de salida");
            System.out.println("Son iguales");
        }
        sc.close();

    }
    }
