package REFORZAMIENTOREDESLAMB;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import unit2.Entrada;

/** Inventario y ventas de una sesión del ejercicio de tienda. */
final class Tienda {

    private static final DateTimeFormatter FECHA = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final ArrayList<Producto> productos = new ArrayList<>();
    private final Entrada entrada;
    private long siguienteVenta = 1;

    private Tienda(Entrada entrada) {
        this.entrada = entrada;
    }

    static void abrir(Entrada entrada) {
        new Tienda(entrada).menu();
    }

    private void menu() {
        entrada.mostrar("Bienvenido a Alfredo's Store.");
        while (true) {
            int opcion = entrada.entero("""
                    1. Registrar un producto
                    2. Realizar una venta
                    3. Calcular el costo de un producto
                    4. Salir
                    """.stripTrailing(), 1, 4);
            switch (opcion) {
                case 1 -> registrar();
                case 2 -> vender();
                case 3 -> cotizar();
                case 4 -> {
                    entrada.mostrar("Gracias por su visita.");
                    return;
                }
            }
        }
    }

    private void registrar() {
        String nombre = entrada.textoObligatorio("Nombre del producto:");
        for (Producto producto : productos) {
            if (producto.nombre.equalsIgnoreCase(nombre)) {
                entrada.mostrar("Ya existe un producto con ese nombre.");
                return;
            }
        }

        String descripcion = entrada.texto("Descripción (opcional):").strip();
        int stock = entrada.entero("Stock inicial:", 0, Integer.MAX_VALUE);
        BigDecimal precio = entrada.dinero("Precio unitario (S/):");

        productos.add(new Producto(nombre, descripcion, precio, stock));
        entrada.mostrar("Producto registrado con código " + productos.size() + ".");
    }

    private Producto seleccionar() {
        if (productos.isEmpty()) {
            entrada.mostrar("Registre al menos un producto.");
            return null;
        }

        StringBuilder catalogo = new StringBuilder("Código del producto:");
        for (int indice = 0; indice < productos.size(); indice++) {
            Producto producto = productos.get(indice);
            catalogo.append("\n").append(indice + 1).append(". ").append(producto.nombre);
            if (!producto.descripcion.isEmpty()) {
                catalogo.append(" — ").append(producto.descripcion);
            }
            catalogo.append(" | stock: ").append(producto.stock)
                    .append(" | ").append(moneda(producto.precio));
        }
        int codigo = entrada.entero(catalogo.toString(), 1, productos.size());
        return productos.get(codigo - 1);
    }

    private void vender() {
        Producto producto = seleccionar();
        if (producto == null) {
            return;
        }
        if (producto.stock == 0) {
            entrada.mostrar("El producto está agotado.");
            return;
        }

        int cantidad = entrada.entero("Cantidad a vender:", 1, Integer.MAX_VALUE);
        if (cantidad > producto.stock) {
            entrada.mostrar("Stock insuficiente. Unidades disponibles: " + producto.stock + ".");
            return;
        }
        String cliente = entrada.textoObligatorio("Nombre del cliente:");
        String dni = entrada.dni("DNI del cliente:");
        String direccion = entrada.textoObligatorio("Dirección del cliente:");

        BigDecimal total = producto.precio.multiply(BigDecimal.valueOf(cantidad));
        producto.stock -= cantidad;
        long numero = siguienteVenta++;
        entrada.mostrar("""
                BOLETA DE VENTA
                Número: %d
                Fecha: %s
                Cliente: %s
                DNI: %s
                Dirección: %s
                Producto: %s
                Cantidad: %d
                Precio unitario: %s
                Total a pagar: %s
                Stock restante: %d""".formatted(numero, LocalDateTime.now().format(FECHA),
                cliente, dni, direccion, producto.nombre, cantidad, moneda(producto.precio),
                moneda(total), producto.stock));
    }

    private void cotizar() {
        Producto producto = seleccionar();
        if (producto == null) {
            return;
        }
        int cantidad = entrada.entero("Cantidad a cotizar:", 1, Integer.MAX_VALUE);
        BigDecimal total = producto.precio.multiply(BigDecimal.valueOf(cantidad));
        entrada.mostrar("Cotización para " + cantidad + " × " + producto.nombre + ": " + moneda(total));
    }

    private static String moneda(BigDecimal importe) {
        return "S/ " + importe.toPlainString();
    }

    private static final class Producto {

        private final String nombre;
        private final String descripcion;
        private final BigDecimal precio;
        private int stock;

        private Producto(String nombre, String descripcion, BigDecimal precio, int stock) {
            this.nombre = nombre;
            this.descripcion = descripcion;
            this.precio = precio;
            this.stock = stock;
        }
    }
}
