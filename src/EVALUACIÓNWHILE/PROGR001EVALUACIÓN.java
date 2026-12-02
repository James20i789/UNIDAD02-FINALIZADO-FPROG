package EVALUACIÓNWHILE;

import unit2.Entrada;

public class PROGR001EVALUACIÓN {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int numero = entrada.entero("Ingrese un número entero:");
            int restante = numero;
            int digitos = 1;
            while (restante <= -10 || restante >= 10) {
                restante /= 10;
                digitos++;
            }
            String unidad = digitos == 1 ? " dígito." : " dígitos.";
            System.out.println("El número " + numero + " tiene " + digitos + unidad);
        });
    }
}
