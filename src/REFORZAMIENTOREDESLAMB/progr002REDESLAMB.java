/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package REFORZAMIENTOREDESLAMB;

import java.util.Scanner;


public class progr002REDESLAMB {

   public static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        double compra = 0, descuento = 0, total = 0;
        int opcion = 0;
        boolean continuar = true;

        System.out.println("DATOS DE ENTRADA: ");
        System.out.println("Ingresa la cantidad de compra: ");

        if (sc.hasNextDouble()) {
            compra = sc.nextDouble();
        } else {
            System.out.println("Error: Ingresa un valor númerico para la compra.");
            return;
        }
        sc.nextLine();
        do {
            System.out.println("***MENU OF OPTION:"
                    + "\n1.Estudiante"
                    + "\n2.Jubilado"
                    + "\n3.PúblicoGeneral"
                    + "\n4.Salir");
            System.out.println("Elige una opción: ");
            if (sc.hasNextDouble()) {
                opcion = sc.nextInt();
            }
            sc.nextLine();

            switch (opcion) {
                case 1:
                    Estudiante();
                    break;
                case 2:
                    Jubilado();
                    break;
                case 3:
                    PúblicoGeneral();
                    break;
                case 4:
                    Salir();
                    continuar = false;
                    break;
                default:
                    System.out.println("DATOS DE SALIDA");
                    System.out.println("XX ERROR: Opción inválida. Por favor, elige una opción del menú.");
            }
            if (opcion >= 1 && opcion <= 3) {
                total = compra - descuento;
                System.out.println("\n.El descuento aplicado es de: S/" + String.format("%.2f", descuento));
                System.out.println("El nuevo total a pagar es de: S/" + String.format("%.2f", total));
            } else {
                System.out.println("DATOS DE SALIDA");
                System.out.println("Error: Ingresa un número para elegir una opción.");
                sc.nextLine();
                }
        } while (continuar);

        sc.close(); 
    }

    private static double Estudiante() {
       double compra = 0;
       return compra * 0.20;
    }

    private static double Jubilado() {
       double compra = 0;
        return compra * 0.30;
    }

    private static double PúblicoGeneral() {
       double compra = 0;
        return compra * 0.10;
    }

    private static void Salir() {
    }

    }

    