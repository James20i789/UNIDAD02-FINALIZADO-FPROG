package REFORZAMIENTOREDESLAMB;

import java.math.BigDecimal;
import java.math.RoundingMode;
import unit2.Entrada;

public class progr001REDESLAMB {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            String vendedor = entrada.textoObligatorio("Nombre del vendedor:");
            int motos = entrada.entero("Motos vendidas:", 0, Integer.MAX_VALUE);
            BigDecimal salario = entrada.dinero("Salario fijo (S/):");
            BigDecimal precio = entrada.dinero("Precio por moto (S/):");

            BigDecimal unidades = BigDecimal.valueOf(motos);
            BigDecimal ventas = precio.multiply(unidades);
            BigDecimal comisionFija = unidades.multiply(new BigDecimal("50.00"));
            BigDecimal comisionPorVenta = ventas.multiply(new BigDecimal("0.05")).setScale(2, RoundingMode.HALF_UP);
            BigDecimal total = salario.add(comisionFija).add(comisionPorVenta);

            System.out.println("Vendedor: " + vendedor);
            System.out.println("Monto vendido: S/ " + ventas.toPlainString());
            System.out.println("Comisión fija: S/ " + comisionFija.toPlainString());
            System.out.println("Comisión porcentual: S/ " + comisionPorVenta.toPlainString());
            System.out.println("Salario total: S/ " + total.toPlainString());
        });
    }
}
