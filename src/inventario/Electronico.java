package inventario;

/**
 * Clase Electronico.
 *
 * HERENCIA: "extends Producto" indica que Electronico es una clase derivada
 * (subclase) de Producto. Hereda código, nombre, precioBase y stock, y agrega
 * su atributo propio: los meses de garantía.
 *
 * Regla de precio: los electrónicos con más de 12 meses de garantía llevan un
 * cargo del 10 % por garantía extendida.
 */
public class Electronico extends Producto {

    private int mesesGarantia;

    public Electronico(String codigo, String nombre, double precioBase, int stock, int mesesGarantia) {
        // super(...) llama al constructor de la clase padre (Producto)
        super(codigo, nombre, precioBase, stock);
        this.mesesGarantia = mesesGarantia;
    }

    /** Implementación propia del método abstracto heredado de Producto. */
    @Override
    public double calcularPrecioFinal() {
        if (mesesGarantia > 12) {
            return precioBase * 1.10;
        }
        return precioBase;
    }

    @Override
    public String getCategoria() {
        return "Electrónico";
    }

    /**
     * Sobrescritura (override) de mostrarInfo(): reutiliza la versión del padre
     * con super.mostrarInfo() y le agrega el dato exclusivo de esta clase.
     */
    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + " | Garantía: " + mesesGarantia + " meses";
    }

    public int getMesesGarantia() { return mesesGarantia; }
}
