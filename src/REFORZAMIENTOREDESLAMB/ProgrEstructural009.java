package REFORZAMIENTOREDESLAMB;

import unit2.Entrada;

public class ProgrEstructural009 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int edad = entrada.entero("Ingrese la edad:", 0, Integer.MAX_VALUE);
            System.out.println(edad >= 18 ? "Mayor de edad" : "Menor de edad");
        });
    }
}
