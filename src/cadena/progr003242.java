package cadena;

import unit2.Entrada;

public class progr003242 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int limite = entrada.entero("Límite de los números pares:", 0, Integer.MAX_VALUE);
            long numero = 2;
            while (numero <= limite) {
                System.out.println(numero);
                numero += 2;
            }
        });
    }
}
