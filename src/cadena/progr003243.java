package cadena;

import unit2.Entrada;

public class progr003243 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int limite = entrada.entero("Límite de la sumatoria:", 0, Integer.MAX_VALUE);
            long suma = 0;
            long numero = 1;
            while (numero <= limite) {
                suma += numero;
                numero++;
            }
            System.out.println("Suma: " + suma);
        });
    }
}
