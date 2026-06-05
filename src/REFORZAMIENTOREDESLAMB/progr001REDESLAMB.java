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
public class progr001REDESLAMB {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        String nombre;
        double salario, motos, valmotors, com1, com2, vent, salTotal;
        
        System.out.println("DATOS DE ENTRADA: ");
        System.out.println("Ingresa un nombre");
        nombre = sc.nextLine();
        System.out.println("Motos vendidas");
        motos = Double.parseDouble(sc.nextLine());
        System.out.println("Salario: S/. ");
        salario = Double.parseDouble(sc.nextLine());
        System.out.println("valor de cada moto");
        valmotors = Double.parseDouble(sc.nextLine());
        
        com1 = motos * 50;
        vent = motos * valmotors;
        com2 = (vent * 5) / 100;
        salTotal = salario + com1 + com2;
        System.out.println("");
        
        System.out.println("DATOS DE SALIDA: ");
        System.out.println(nombre);
        System.out.println("el salario fijo es: s/" + salario);
        System.out.println("ha vendido: " + motos);
        System.out.println("cada moto cuesta:" + valmotors);
        System.out.println("ganancia de motos:" + vent);
        System.out.println("el salario total de: " + nombre + "es de s/" + salTotal);
        sc.close();
    }

}
    

