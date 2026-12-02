package REFORZAMIENTOREDESLAMB;

import unit2.Entrada;

public class ProgrEstructural001 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int numero = entrada.entero("Ingrese un número entero:");
            if (numero > 0) {
                System.out.println(numero + " es positivo.");
            } else if (numero < 0) {
                System.out.println(numero + " es negativo.");
            } else {
                System.out.println("El número es cero.");
            }
        });
    }
}
