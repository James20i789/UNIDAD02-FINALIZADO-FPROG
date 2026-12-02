package unit2;

import java.math.BigDecimal;
import java.math.MathContext;

public final class Matematica {

    public static final int MAXIMO_FACTORIAL = 1000;
    private static final BigDecimal NOTA_MINIMA = BigDecimal.valueOf(13);

    private Matematica() {
    }

    public static void mostrarFibonacci(Entrada entrada) {
        int limite = entrada.entero("Límite de Fibonacci:", 0, Integer.MAX_VALUE);
        long actual = 0;
        long siguiente = 1;
        StringBuilder serie = new StringBuilder();
        while (actual <= limite) {
            if (!serie.isEmpty()) {
                serie.append(' ');
            }
            serie.append(actual);
            long suma = actual + siguiente;
            actual = siguiente;
            siguiente = suma;
        }
        entrada.mostrar(serie.toString());
    }

    public static boolean esPrimo(int numero) {
        if (numero < 2) {
            return false;
        }
        for (int divisor = 2; divisor <= numero / divisor; divisor++) {
            if (numero % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    public static void mostrarAnalisis(int numero) {
        System.out.println(numero % 2 == 0 ? "Par" : "Impar");
        if (numero < 0) {
            System.out.println("Negativo");
        } else if (numero > 0) {
            System.out.println("Positivo");
        } else {
            System.out.println("Neutro");
        }
        System.out.println(esPrimo(numero) ? "Primo" : "No es primo");
    }

    public static boolean aprobado(BigDecimal nota) {
        return nota.compareTo(NOTA_MINIMA) >= 0;
    }

    public static void mostrarPromedio(Entrada entrada, int cantidad) {
        BigDecimal suma = BigDecimal.ZERO;
        for (int indice = 0; indice < cantidad; indice++) {
            BigDecimal nota = entrada.nota("Nota " + (indice + 1) + " (0 a 20):");
            suma = suma.add(nota);
        }
        BigDecimal divisor = BigDecimal.valueOf(cantidad);
        BigDecimal promedio = suma.divide(divisor, MathContext.DECIMAL128);
        BigDecimal umbral = divisor.multiply(NOTA_MINIMA);
        String estado = suma.compareTo(umbral) >= 0 ? "Aprobado" : "Desaprobado";
        entrada.mostrar(estado + ". Promedio: " + promedio.stripTrailingZeros().toPlainString());
    }
}
