/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MODULARIDAD;

import java.util.Scanner;

public class PROGCALCULATORMULTIPLEMODUL {

    public static void inicio() {
        Scanner sc = new Scanner(System.in);
        double a, b;
        int operación;

        System.out.println("Ingrese a:");
        a = Double.parseDouble(sc.nextLine());
        System.out.println("Ingrese b: ");
        b = Double.parseDouble(sc.nextLine());

        System.out.println("***MENU OF OPTION:"
                + "\n1.Suma"
                + "\n2.Resta"
                + "\n3.Multiplicación"
                + "\n4.División");
        System.out.println("Ingresa la operación: ");
        operación = Integer.parseInt(sc.nextLine());
        menu(a, b, operación);
    }

    public static void menu(double a, double b, int op) {
        switch (op) {
            case 1:
                suma(a, b);
                break;
            case 2:
                resta(a, b);
                break;
            case 3:
                multi(a, b);
                break;
            case 4:
                div(a, b);
                break;
            default:
                throw new AssertionError();
        }
    }

    public static void suma(double a, double b) {
        double result = a + b;
        System.out.println("suma: " + result);
    }

    public static void resta(double a, double b) {
        double result = a - b;
        System.out.println("resta: " + result);
    }

    public static void multi(double a, double b) {
        double result = a * b;
        System.out.println("multi: " + result);
    }

    public static void div(double a, double b) {
        double result = a / b;
        System.out.println("div: " + result);
    }

    public static void main(String[] args) {
        inicio();
    }
}
