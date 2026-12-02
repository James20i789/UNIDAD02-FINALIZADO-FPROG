package cadena;

import unit2.Entrada;

public class progr00313 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            String primero = entrada.texto("Primer texto:");
            String segundo = entrada.texto("Segundo texto:");
            int comparacion = primero.compareTo(segundo);
            if (comparacion < 0) {
                System.out.println(primero + " va antes que " + segundo);
            } else if (comparacion > 0) {
                System.out.println(primero + " va después que " + segundo);
            } else {
                System.out.println("Son iguales");
            }
        });
    }
}
