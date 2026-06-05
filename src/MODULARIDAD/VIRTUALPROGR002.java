/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MODULARIDAD;

import java.util.Scanner;

public class VIRTUALPROGR002 {
    //Tabla de multiplicar y que devuelva
private static final Scanner sc = new Scanner(System.in);
 
    public static void inicio(){
        int n;
        System.out.println("Ingresa un número: ");
        n = Integer.parseInt(sc.nextLine());

        rest (n);
    
}
    public static int rest(int n){
        for (int a = 1; a <= n; a++) {
            for (int b = 1; b <=12; b++) {
                System.out.println(a+"x"+b+"="+a*b);
               } 
            }
    return 0;
        }
    public static void main(String[] args) {
        inicio();
}
}