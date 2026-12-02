package MODULARIDAD;

import java.math.BigDecimal;
import unit2.Entrada;
import unit2.Matematica;

public class PROGR0096LOG {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            entrada.mostrar(saludo());
            BigDecimal nota = entrada.nota("Ingrese la nota (0 a 20):");
            entrada.mostrar(Boolean.toString(Matematica.aprobado(nota)));
        });
    }

    public static String saludo() {
        return "BIENVENIDO AL SISTEMA";
    }
}
