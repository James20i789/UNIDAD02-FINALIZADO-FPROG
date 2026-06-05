/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package REFORZAMIENTOREDESLAMB;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ProgrEstructural003 {
    //Menu de Opciones. DO - WHILE + IF - ELSE
private static Scanner leer = new Scanner(System.in);
    public static void menuopciones() {
        int op;
        System.out.println("\n========================================");
        System.out.println("             MENU PRINCIPAL               ");
        System.out.println("=========================================");
        System.out.println("1. SALUDAR");
        System.out.println("2. DESPEDIR");
        System.out.println("3. SALIR");
         
        op = Integer.parseInt(leer.nextLine());
        switch (op) {
            case 1:
                System.out.println("Hello everyone");
                menuopciones();
                break;
            case 2:
                System.out.println("Gus baisss");
                menuopciones();
                break;
            case 3:
                System.out.println("Exitttt.... ");
                menuopciones();
                break;
            default:
                throw new AssertionError();
        }
    }
    public static void main(String[] args) {
        menuopciones();
    }
}


