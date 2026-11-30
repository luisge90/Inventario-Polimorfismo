package inventario;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Programa principal del Sistema de Gestión de Inventarios.
 *
 * Instancia objetos de las subclases y demuestra el polimorfismo: todos se
 * guardan en una lista de tipo Producto (la clase base) y se tratan de la misma
 * manera, pero cada uno responde con su propio comportamiento.
 */
public class Main {

    private static int pruebasOk = 0;
    private static int pruebasFallidas = 0;

    public static void main(String[] args) {

        // Producto p = new Producto("X", "X", 0, 0);
        // La línea anterior NO compila: Producto es abstracta y no se puede instanciar.

        // 1. Se crea el inventario. La lista es de tipo Producto, pero guarda
        //    objetos Electronico, Alimento y Ropa (referencia de la clase base
        //    apuntando a objetos de clases derivadas).
        List<Producto> inventario = new ArrayList<>();
        inventario.add(new Electronico("E01", "Audífonos inalámbricos", 800.00, 15, 6));
        inventario.add(new Electronico("E02", "Laptop 14 pulgadas", 12000.00, 5, 24));
        inventario.add(new Alimento("A01", "Yogur natural 1 L", 45.00, 30, LocalDate.now().plusDays(2)));
        inventario.add(new Alimento("A02", "Arroz 1 kg", 32.00, 50, LocalDate.now().plusDays(180)));
        inventario.add(new Ropa("R01", "Chamarra impermeable", 1200.00, 8, "M", false));
        inventario.add(new Ropa("R02", "Playera básica", 250.00, 40, "L", true));

        // 2. POLIMORFISMO EN TIEMPO DE EJECUCIÓN
        //    El mismo llamado (mostrarInfo / calcularPrecioFinal) se comporta
        //    distinto según el tipo real de cada objeto.
        System.out.println("=== INVENTARIO ===");
        double valorTotal = 0;
        for (Producto p : inventario) {
            System.out.println(p.mostrarInfo());
            valorTotal += p.calcularPrecioFinal() * p.getStock();
        }
        System.out.printf("Valor total del inventario: $%.2f%n%n", valorTotal);

        // 3. POLIMORFISMO CON LA INTERFAZ
        //    Solo los productos que implementan Descontable entran aquí.
        System.out.println("=== PRODUCTOS CON DESCUENTO ===");
        for (Producto p : inventario) {
            if (p instanceof Descontable d) {
                System.out.printf("%s: %.0f %% de descuento%n", p.getNombre(), d.calcularDescuento() * 100);
            }
        }
        System.out.println();

        // 4. SOBRECARGA (polimorfismo en tiempo de compilación)
        System.out.println("=== MOVIMIENTOS DE STOCK ===");
        Producto playera = inventario.get(5);
        playera.agregarStock(10);                        // versión con 1 parámetro
        playera.agregarStock(5, "devolución de cliente"); // versión con 2 parámetros
        System.out.println("  Stock actual de la playera: " + playera.getStock());

        // 5. MANEJO DE EXCEPCIONES
        Producto laptop = inventario.get(1);
        try {
            laptop.vender(2);
            System.out.println("  Venta de 2 laptops registrada. Stock: " + laptop.getStock());
            laptop.vender(10); // provoca la excepción
        } catch (StockInsuficienteException e) {
            System.out.println("  ERROR: " + e.getMessage());
        } finally {
            System.out.println("  Operación de venta finalizada.");
        }
        System.out.println();

        // 6. PRUEBAS: se verifica que cada subclase responda con su propia regla.
        ejecutarPruebas();
    }

    /** Pruebas sencillas que comparan el resultado obtenido con el esperado. */
    private static void ejecutarPruebas() {
        System.out.println("=== PRUEBAS ===");

        Producto e1 = new Electronico("T1", "Prueba garantía corta", 1000, 1, 12);
        Producto e2 = new Electronico("T2", "Prueba garantía larga", 1000, 1, 24);
        Producto a1 = new Alimento("T3", "Prueba por caducar", 100, 1, LocalDate.now().plusDays(1));
        Producto a2 = new Alimento("T4", "Prueba fresco", 100, 1, LocalDate.now().plusDays(30));
        Producto r1 = new Ropa("T5", "Prueba en temporada", 500, 1, "S", true);
        Producto r2 = new Ropa("T6", "Prueba fuera de temporada", 500, 1, "S", false);

        verificar("Electrónico con 12 meses no lleva cargo", e1.calcularPrecioFinal(), 1000);
        verificar("Electrónico con 24 meses lleva 10 % de cargo", e2.calcularPrecioFinal(), 1100);
        verificar("Alimento por caducar tiene 30 % de descuento", a1.calcularPrecioFinal(), 70);
        verificar("Alimento fresco conserva su precio", a2.calcularPrecioFinal(), 100);
        verificar("Ropa en temporada conserva su precio", r1.calcularPrecioFinal(), 500);
        verificar("Ropa fuera de temporada tiene 20 % de descuento", r2.calcularPrecioFinal(), 400);
        verificar("La categoría depende del tipo real", e1.getCategoria().equals("Electrónico")
                && a1.getCategoria().equals("Alimento") && r1.getCategoria().equals("Ropa") ? 1 : 0, 1);

        // Prueba de la excepción: vender más del stock debe fallar
        boolean lanzoExcepcion = false;
        try {
            r1.vender(5);
        } catch (StockInsuficienteException ex) {
            lanzoExcepcion = true;
        }
        verificar("Vender más del stock lanza StockInsuficienteException", lanzoExcepcion ? 1 : 0, 1);

        System.out.println("Resultado: " + pruebasOk + " pruebas correctas, " + pruebasFallidas + " fallidas.");
    }

    private static void verificar(String descripcion, double obtenido, double esperado) {
        if (Math.abs(obtenido - esperado) < 0.001) {
            pruebasOk++;
            System.out.println("  [OK]    " + descripcion);
        } else {
            pruebasFallidas++;
            System.out.println("  [FALLA] " + descripcion + " (esperado " + esperado + ", obtenido " + obtenido + ")");
        }
    }
}
