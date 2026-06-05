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
public class PROGR0096LOG {

    public static String saludo() {
        String message = "Welcome to System";
        return message;
    }
    public static boolean AreYouHappy(){
        boolean flag;
        Scanner sc = new Scanner(System.in);
        int nota;
        nota = Integer.parseInt(sc.nextLine());
        if (nota>=13) {
            flag = true;
        } else {
            flag = false;
        }
        return flag;
    }
    public static void main(String[] args) {
        System.out.println(saludo().toUpperCase());
        System.out.println(AreYouHappy());
    }
    
}
