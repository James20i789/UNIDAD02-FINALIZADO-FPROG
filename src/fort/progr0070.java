package fort;

import unit2.Entrada;

public class progr0070 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            String numero = entrada.texto("Ingrese un número entero:").strip();
            while (!numero.matches("[+-]?[0-9]+")) {
                entrada.mostrar("Ingrese un entero escrito con dígitos del 0 al 9.");
                numero = entrada.texto("Ingrese un número entero:").strip();
            }
            int inicio = Character.isDigit(numero.charAt(0)) ? 0 : 1;
            long suma = 0;
            for (int indice = inicio; indice < numero.length(); indice++) {
                suma += numero.charAt(indice) - '0';
            }
            System.out.println("Cantidad de dígitos: " + (numero.length() - inicio));
            System.out.println("Suma de dígitos: " + suma);
        });
    }
}
