/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MODULARIDAD;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class VIRTUALPROGR001FACTORIALCASE {
    //FACTORIALES
 private static Scanner sc = new Scanner(System.in);
 
    public static int factorial(int num) {
        int fac = 1;
        for (int i = 1; i <= num; i++) {
            fac*=i;
}
        return fac;
}
    public static void inicio() {
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.print("Numero: ");
        num = Integer.parseInt(sc.nextLine());
        int result = factorial(num);
        System.out.println("fac: "+result);
        System.out.println("factorial: "+factorial(num));
        System.out.println(num + "!= " + factorial(num));
        sc.close();
}
    public static void main(String[] args) {
        inicio();
}
}