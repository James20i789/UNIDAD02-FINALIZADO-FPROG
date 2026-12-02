package MODULARIDAD;

import java.math.BigInteger;
import unit2.Entrada;
import unit2.Matematica;

public class VIRTUALPROGR001FACTORIALCASE {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int numero = entrada.entero("Número para el factorial:", 0, Matematica.MAXIMO_FACTORIAL);
            System.out.println(numero + "! = " + factorialExacto(numero));
        });
    }

    public static int factorial(int numero) {
        return factorialExacto(numero).intValueExact();
    }

    public static BigInteger factorialExacto(int numero) {
        if (numero < 0 || numero > Matematica.MAXIMO_FACTORIAL) {
            throw new IllegalArgumentException("Número fuera del rango del factorial.");
        }
        BigInteger resultado = BigInteger.ONE;
        for (int factor = 2; factor <= numero; factor++) {
            resultado = resultado.multiply(BigInteger.valueOf(factor));
        }
        return resultado;
    }
}
