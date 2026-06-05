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
public class ProgrEstructural010 {
    //INGRESA 5 NOTAS. CALCULA EL PROMEDIO Y DECIR SI ESTÁ APROBADO O NO. FOR + IF - ELSE
    //PRUEBA
    public static void main(String[] args) {
        // SACAR 10 NOTAS Y UN PROMEDIO FINAL, CON PROMEDIO MAYOR DE 13 APRUEBA Y EL RESTO NO
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa la primera nota: ");
        double nota1 = sc.nextDouble();

        System.out.print("Ingresa la segunda nota: ");
        double nota2 = sc.nextDouble();

        System.out.print("Ingresa la tercera nota: ");
        double nota3 = sc.nextDouble();
        
        System.out.print("Ingresa la cuarta nota: ");
        double nota4 = sc.nextDouble();
        
        System.out.print("Ingresa la quinta nota: ");
        double nota5 = sc.nextDouble();
        
        System.out.print("Ingresa la sexta nota: ");
        double nota6 = sc.nextDouble();
        
        System.out.print("Ingresa la septima nota: ");
        double nota7 = sc.nextDouble();
        
        System.out.print("Ingresa la octava nota: ");
        double nota8 = sc.nextDouble();
        
        System.out.print("Ingresa la novena nota: ");
        double nota9 = sc.nextDouble();
        
        System.out.print("Ingresa la décima nota: ");
        double nota10 = sc.nextDouble();
        
        
        // LA  FORMULA A REALIZAR
        double promedio = (nota1 + nota2 + nota3+nota4+nota5+nota5+nota6+nota7+nota8+nota9+nota10) / 10;

        if (promedio > 13) {
            System.out.println("Aprobado. Promedio: " + promedio);
        } else {
            System.out.println("Desaprobado. Promedio: " + promedio);
        }

        sc.close();
    }
}
