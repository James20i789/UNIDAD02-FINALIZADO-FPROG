package REFORZAMIENTOREDESLAMB;

import unit2.Entrada;

public class ProgrEstructural007 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            long cantidad = 0;
            String pregunta = "Ingrese un entero (0 para terminar):";
            for (int numero = entrada.entero(pregunta); numero != 0; numero = entrada.entero(pregunta)) {
                cantidad++;
            }
            System.out.println("Cantidad de valores ingresados antes del 0: " + cantidad);
        });
    }
}
