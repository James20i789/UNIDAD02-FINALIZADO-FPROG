package REFORZAMIENTOREDESLAMB;

import unit2.Entrada;

public class ProgrEstructural002 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int numero = entrada.entero("Ingrese un número entero:");
            System.out.println(numero + (numero % 2 == 0 ? " es par." : " es impar."));
        });
    }
}
