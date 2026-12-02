package MODULARIDAD;

import unit2.Entrada;

public class PROGCALCULATORMULTIPLEMODUL {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            double primero = entrada.decimal("Primer número:", -Double.MAX_VALUE, Double.MAX_VALUE);
            double segundo = entrada.decimal("Segundo número:", -Double.MAX_VALUE, Double.MAX_VALUE);
            int opcion = entrada.entero("1. Suma | 2. Resta | 3. Multiplicación | 4. División", 1, 4);
            menu(primero, segundo, opcion);
        });
    }

    public static void menu(double a, double b, int opcion) {
        switch (opcion) {
            case 1 -> suma(a, b);
            case 2 -> resta(a, b);
            case 3 -> multi(a, b);
            case 4 -> div(a, b);
            default -> System.out.println("Opción inválida.");
        }
    }

    public static void suma(double a, double b) {
        mostrar("Suma", a + b);
    }

    public static void resta(double a, double b) {
        mostrar("Resta", a - b);
    }

    public static void multi(double a, double b) {
        mostrar("Multiplicación", a * b);
    }

    public static void div(double a, double b) {
        if (b == 0) {
            System.out.println("No se puede dividir entre cero.");
            return;
        }
        mostrar("División", a / b);
    }

    private static void mostrar(String operacion, double resultado) {
        if (Double.isFinite(resultado)) {
            System.out.println(operacion + ": " + resultado);
        } else {
            System.out.println("El resultado está fuera del rango numérico.");
        }
    }
}
