package REFORZAMIENTOREDESLAMB;

import java.math.BigDecimal;
import java.math.RoundingMode;
import unit2.Entrada;

public class progr002REDESLAMB {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            BigDecimal compra = entrada.dinero("Importe de la compra (S/):");
            while (true) {
                int opcion = entrada.entero("1. Estudiante | 2. Jubilado | 3. Público general | 4. Salir", 1, 4);
                if (opcion == 4) {
                    System.out.println("Hasta luego.");
                    return;
                }

                int porcentaje = switch (opcion) {
                    case 1 -> 20;
                    case 2 -> 30;
                    default -> 10;
                };
                BigDecimal descuento = compra.multiply(BigDecimal.valueOf(porcentaje, 2)).setScale(2, RoundingMode.HALF_UP);
                System.out.println("Descuento (" + porcentaje + " %): S/ " + descuento.toPlainString());
                System.out.println("Total a pagar: S/ " + compra.subtract(descuento).toPlainString());
            }
        });
    }
}
