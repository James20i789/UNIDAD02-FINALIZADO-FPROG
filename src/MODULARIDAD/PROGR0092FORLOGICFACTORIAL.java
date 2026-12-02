package MODULARIDAD;

import java.math.BigInteger;
import unit2.Entrada;
import unit2.Matematica;

public class PROGR0092FORLOGICFACTORIAL {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int numero = entrada.entero("Número para el factorial:", 0, Matematica.MAXIMO_FACTORIAL);
            prob(1, numero);
        });
    }

    public static void prob(int acumulado, int numero) {
        if (numero < 0 || numero > Matematica.MAXIMO_FACTORIAL) {
            throw new IllegalArgumentException("Número fuera del rango del factorial.");
        }
        BigInteger resultado = BigInteger.valueOf(acumulado);
        for (int factor = numero; factor >= 1; factor--) {
            resultado = resultado.multiply(BigInteger.valueOf(factor));
        }
        System.out.println(numero + "! = " + resultado);
    }
}
