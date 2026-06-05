/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MODULARIDAD;

import java.util.Scanner;

/**
 *
 * @author @copyright JK ARS 2025
 */
public class PROGR0090MODU {

    public static void message(String text) {
        System.out.println("Hola" + text);
    }

    public static void main(String[] args) {
        String name = "James Rios";
        message(name);
    }
    public static void process(){
        Scanner sc = new Scanner(System.in);
        
        String description;
        System.out.println("Ingrese un texto");
        description = sc.nextLine();
        //Envío el mensaje a otro método de entrada
        message(description);
    }
    //entrada
    }
    

