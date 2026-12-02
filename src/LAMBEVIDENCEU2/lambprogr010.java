package LAMBEVIDENCEU2;

import java.math.BigInteger;
import unit2.Entrada;
import unit2.Matematica;

public class lambprogr010 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int numero = entrada.entero("Número para el factorial:", 0, Matematica.MAXIMO_FACTORIAL);
            BigInteger resultado = BigInteger.ONE;
            if (numero > 0) {
                int factor = numero;
                do {
                    resultado = resultado.multiply(BigInteger.valueOf(factor));
                    factor--;
                } while (factor >= 1);
            }
            System.out.println(numero + "! = " + resultado);
        });
    }
}
