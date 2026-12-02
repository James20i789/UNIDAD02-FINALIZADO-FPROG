package MODULARIDAD;

import unit2.Entrada;

public class PROGR00942LOG {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int numero = entrada.entero("Número decimal:", 0, Integer.MAX_VALUE);
            decimalBinarioWhile(numero);
            decimalBinarioFOR(numero);
        });
    }

    public static void decimalBinarioWhile(int numero) {
        StringBuilder binario = iniciarBinario(numero);
        while (numero > 0) {
            binario.append(numero % 2);
            numero /= 2;
        }
        System.out.println("Binario (while): " + binario.reverse());
    }

    public static void decimalBinarioFOR(int numero) {
        StringBuilder binario = iniciarBinario(numero);
        for (int restante = numero; restante > 0; restante /= 2) {
            binario.append(restante % 2);
        }
        System.out.println("Binario (for): " + binario.reverse());
    }

    private static StringBuilder iniciarBinario(int numero) {
        if (numero < 0) {
            throw new IllegalArgumentException("Ingrese un número no negativo.");
        }
        return new StringBuilder(numero == 0 ? "0" : "");
    }
}
