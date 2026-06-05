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
public class PROGR0091MODUL {

    public static void saludar(String text) {
        System.out.println("Saludo: " + text);
    }

    public static void inicio() {
        Scanner sc = new Scanner(System.in);
        String text;
        System.out.println("Ingresa su saludo: ");
        text = sc.nextLine();
        saludar(text);
        sc.close();
    }

    public static void main(String[] args) {
        inicio();
    }
}
