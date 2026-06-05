/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ReforzamientoAlgoritms;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Progr001MaratónFIA {
    
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        
        System.out.println("\n==============================================================");
        System.out.println("     Bienvenido al sistema de inscripciones de la MARATÓN FIA     ");
        System.out.println("================================================================");
        System.out.println("Universidad Peruana Unión - SEDE TARAPOTO");
        System.out.println("Para finalizar el registro, ingrese DNI = 0 y nombre = 'FINISH'");
        System.out.println("----------------------------------------------------------------");
        
        while (true) {
            // Solicitar - INGRESAR datos del participante
            System.out.print("INGRESE DNI: ");
            int dni = sc.nextInt();
            sc.nextLine(); 
            
            System.out.print("INGRESE NOMBRE: ");
            String nombre = sc.nextLine();
            
            // Verificar condición de salida
            if (dni == 0 && nombre.equalsIgnoreCase("FINISH")) {
                System.out.println("REGISTRO FINALIZADO. ¡Gracias por participar! ");
                break;
            }
            
            System.out.print("INGRESE EDAD: ");
            int edad = sc.nextInt();
            sc.nextLine(); 
            
            // Determinar la categoría
            String categoria;
            if (edad >= 6 && edad <= 10) {
                categoria = "Menores - SECTION A";
            } else if (edad >= 11 && edad <= 17) {
                categoria = "Menores - SECTION B";
            } else if (edad >= 18 && edad <= 30) {
                categoria = "Juveniles";
            } else if (edad >= 31 && edad <= 50) {
                categoria = "Adultos";
            } else if (edad > 50) {
                categoria = "Adultos mayores";
            } else {
                categoria = "NO CUMPLE CON LA EDAD MINIMA (6 años)";
            }
            
            // Mostrar resultados
            System.out.println("DATOS DE SALIDA");
            System.out.println("\nResumen de inscripción:");
            System.out.println("DNI: " + dni);
            System.out.println("Nombre: " + nombre);
            System.out.println("Edad: " + edad);
            System.out.println("Categoría: " + categoria);
            System.out.println("----------------------------------\n");
        }
        
        sc.close();
    }
}
