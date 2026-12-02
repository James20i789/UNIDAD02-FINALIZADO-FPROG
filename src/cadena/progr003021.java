package cadena;

import unit2.Entrada;

public class progr003021 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            String primero = entrada.texto("Primer texto:");
            String segundo = entrada.texto("Segundo texto:");
            System.out.println(primero.length() == segundo.length() ? "Tienen la misma longitud" : "Tienen distinta longitud");
        });
    }
}
