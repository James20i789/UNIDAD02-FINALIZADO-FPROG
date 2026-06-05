/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MODULARIDAD;

import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author @copyright JK ARS 2025
 */
public class PROGR0093LOGIC {

    private static final Scanner sc = new Scanner(System.in);
    
    public static void saludar() {
        String mensaje;
        System.out.println("ingrese un saludo");
        mensaje = sc.nextLine();

        System.out.println("mensaje: " + mensaje);
    }

    public static void calcularEdad() {
        int NowYear, BornYear = 0, edad;
        System.out.println("DATOS DE ENTRADA");
        System.out.println("ingrese el año de su nacimiento");
        NowYear = Integer.parseInt(sc.nextLine());
        NowYear = LocalDate.now().getYear();
        edad = NowYear - BornYear;
        System.out.println("edad: " + edad);
    }

    public static void biciesto() {
        int num;
        System.out.println("Ingrese un año:");
        num = Integer.parseInt(sc.nextLine());
        if ((num % 4 == 0 && num % 100 != 0) || num % 400 == 0) {
            System.out.println("ES UN AÑO BICIESTO: ");
        } else {
            System.out.println("NO ES UN AÑO BICIESTO: ");
        }
    }

    public static void salir() {
        System.out.println("GOODBYE I´M TIRED: ");
    }

    public static void menu(int op) {
        switch (op) {
            case 1:
                saludar();
                break;
            case 2:
                calcularEdad();
                break;
            case 3:
                biciesto();
                break;
            case 4:
                salir();
                break;
            default:
                throw new AssertionError();
        }
    }

    public static void inicio() {
        int op;

        System.out.println("ingrese op:");
        op = Integer.parseInt(sc.nextLine());

        System.out.println("*MENU DE OPTION"
                + "\n1.saludar"
                + "\n2.calcularEdad"
                + "\n3.biciesto"
                + "\n4.salir");
        System.out.println("Ingrese la operacion");
        op = Integer.parseInt(sc.nextLine());
        menu(op);
    }

    public static void main(String[] args) {
        inicio();
    }
}
