package MODULARIDAD;

import unit2.Entrada;

public class PROGR00941LOG {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> decimalBinario(entrada.entero("Número decimal:", 0, Integer.MAX_VALUE)));
    }

    public static void decimalBinario(int numero) {
        if (numero < 0) {
            throw new IllegalArgumentException("Ingrese un número no negativo.");
        }
        StringBuilder binario = new StringBuilder();
        do {
            binario.append(numero % 2);
            numero /= 2;
        } while (numero > 0);
        System.out.println("Binario (do-while): " + binario.reverse());
    }
}
