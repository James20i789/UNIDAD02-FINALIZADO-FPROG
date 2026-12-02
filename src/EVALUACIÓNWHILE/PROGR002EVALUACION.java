package EVALUACIÓNWHILE;

import unit2.Entrada;

public class PROGR002EVALUACION {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int limite = entrada.entero("Límite de la suma de pares:", 0, Integer.MAX_VALUE);
            long suma = 0;
            long par = 2;
            while (par <= limite) {
                suma += par;
                par += 2;
            }
            System.out.println("La suma de los números pares hasta " + limite + " es: " + suma);
        });
    }
}
