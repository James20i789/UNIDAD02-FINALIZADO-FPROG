/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MODULARIDAD;

import static MODULARIDAD.PROGR00941LOG.decimalBinario;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class PROGR00942LOG {

    public static void inicio(){
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.println("Ingresa un número: ");
        num = Integer.parseInt(sc.nextLine());
        decimalBinario(num);
        sc.close();
    }
    //WHILEPROCESS
    public static void decimalBinarioWhile(int num){
        System.out.println("Número: " + num);
        int residuo = 0, potencia = 0, result = 0;
        while (num>0) {            
           residuo = num / 2;
           num = num / 2;
           result += residuo * Math.pow(10, potencia);
           potencia ++;
        }
        System.out.println("Resultado: " + result);
    }
    //FORPROCESS
    public static void decimalBinarioFOR(int num){
       System.out.println("Número: " + num);
        int residuo = 0, potencia = 0, result = 0;
        for (;result>0; potencia++) {
           residuo = num / 2;
           num = num / 2;
           result += residuo * Math.pow(10, potencia);
           potencia ++;
        }
        System.out.println("Resultado: " + result);
    }
    public static void main(String[] args) {
         inicio();
    }
    
}
