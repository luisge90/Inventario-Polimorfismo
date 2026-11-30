package inventario;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Clase Alimento.
 *
 * HERENCIA: deriva de Producto ("extends Producto").
 * INTERFAZ: además implementa Descontable ("implements Descontable"), así que
 * está obligada a definir calcularDescuento().
 *
 * Regla de precio: si al alimento le quedan 3 días o menos para caducar,
 * se vende con 30 % de descuento.
 */
public class Alimento extends Producto implements Descontable {

    private LocalDate fechaCaducidad;

    public Alimento(String codigo, String nombre, double precioBase, int stock, LocalDate fechaCaducidad) {
        super(codigo, nombre, precioBase, stock);
        this.fechaCaducidad = fechaCaducidad;
    }

    /** Días que faltan para la fecha de caducidad (negativo si ya caducó). */
    public long diasParaCaducar() {
        return ChronoUnit.DAYS.between(LocalDate.now(), fechaCaducidad);
    }

    /** Método exigido por la interfaz Descontable. */
    @Override
    public double calcularDescuento() {
        return (diasParaCaducar() <= 3) ? 0.30 : 0.0;
    }

    /** Implementación propia del método abstracto: aplica el descuento. */
    @Override
    public double calcularPrecioFinal() {
        return precioBase * (1 - calcularDescuento());
    }

    @Override
    public String getCategoria() {
        return "Alimento";
    }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + " | Caduca en " + diasParaCaducar() + " días";
    }
}
