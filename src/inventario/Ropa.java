package inventario;

/**
 * Clase Ropa.
 *
 * HERENCIA: deriva de Producto ("extends Producto").
 * INTERFAZ: implementa Descontable.
 *
 * Regla de precio: la ropa fuera de temporada tiene 20 % de descuento.
 */
public class Ropa extends Producto implements Descontable {

    private String talla;
    private boolean enTemporada;

    public Ropa(String codigo, String nombre, double precioBase, int stock, String talla, boolean enTemporada) {
        super(codigo, nombre, precioBase, stock);
        this.talla = talla;
        this.enTemporada = enTemporada;
    }

    /** Método exigido por la interfaz Descontable. */
    @Override
    public double calcularDescuento() {
        return enTemporada ? 0.0 : 0.20;
    }

    /** Implementación propia del método abstracto: aplica el descuento. */
    @Override
    public double calcularPrecioFinal() {
        return precioBase * (1 - calcularDescuento());
    }

    @Override
    public String getCategoria() {
        return "Ropa";
    }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + " | Talla: " + talla + (enTemporada ? "" : " | Fuera de temporada");
    }
}
