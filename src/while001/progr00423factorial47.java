package while001;

import java.math.BigInteger;
import unit2.Entrada;
import unit2.Matematica;

public class progr00423factorial47 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int numero = entrada.entero("Número para el factorial:", 0, Matematica.MAXIMO_FACTORIAL);
            BigInteger resultado = BigInteger.ONE;
            int factor = numero;
            while (factor >= 1) {
                resultado = resultado.multiply(BigInteger.valueOf(factor));
                factor--;
            }
            System.out.println(numero + "! = " + resultado);
        });
    }
}
