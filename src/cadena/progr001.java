package cadena;

import java.util.Locale;
import unit2.Entrada;

public class progr001 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            String texto = entrada.texto("Ingrese un texto:");
            System.out.println("Valor inicial: " + texto);
            System.out.println("Mayúsculas: " + texto.toUpperCase(Locale.ROOT));
            System.out.println("Minúsculas: " + texto.toLowerCase(Locale.ROOT));
            System.out.println("Sin espacios en los extremos: " + texto.strip());
            System.out.println("Longitud: " + texto.length());
            if (texto.length() >= 7) {
                System.out.println("Subcadena desde 7: " + texto.substring(7));
            }
            if (texto.length() >= 10) {
                System.out.println("Subcadena entre 2 y 10: " + texto.substring(2, 10));
            }
            for (int indice = 0; indice < Math.min(texto.length(), 9); indice++) {
                System.out.println("Carácter " + indice + ": " + texto.charAt(indice));
            }
            if (!texto.isEmpty()) {
                System.out.println("Último carácter: " + texto.charAt(texto.length() - 1));
            }
        });
    }
}
