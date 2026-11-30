package inventario;

/**
 * Clase abstracta Producto.
 *
 * Es la clase base (superclase) de todo el sistema de inventarios. Define los
 * atributos y comportamientos que comparten TODOS los productos: código, nombre,
 * precio base y stock.
 *
 * Al ser abstracta NO se puede instanciar directamente (new Producto(...) marca
 * error de compilación). Solo sirve como plantilla para que otras clases hereden
 * de ella con la palabra reservada "extends".
 *
 * HERENCIA: Electronico, Alimento y Ropa heredan de Producto. Eso significa que
 * reciben automáticamente sus atributos y métodos concretos (getters, agregarStock,
 * vender, mostrarInfo) sin tener que volver a escribirlos.
 */
public abstract class Producto {

    // Atributos comunes. Son "protected" para que las clases hijas puedan usarlos
    // directamente, pero el resto del programa no pueda modificarlos sin control.
    protected String codigo;
    protected String nombre;
    protected double precioBase;
    protected int stock;

    /**
     * Constructor de la clase base. Las subclases lo llaman con super(...)
     * para inicializar la parte "común" del objeto.
     */
    public Producto(String codigo, String nombre, double precioBase, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.stock = stock;
    }

    // ---------------------------------------------------------------------
    // MÉTODOS ABSTRACTOS
    // Solo se declara su firma; no tienen cuerpo. Cada subclase está OBLIGADA
    // a implementarlos con @Override. Aquí nace el polimorfismo: el mismo
    // método se comporta distinto según el tipo real del objeto.
    // ---------------------------------------------------------------------

    /** Calcula el precio final de venta según las reglas de cada tipo de producto. */
    public abstract double calcularPrecioFinal();

    /** Devuelve el nombre de la categoría del producto. */
    public abstract String getCategoria();

    // ---------------------------------------------------------------------
    // MÉTODOS CONCRETOS (heredados tal cual por todas las subclases)
    // ---------------------------------------------------------------------

    /**
     * Muestra la información general del producto. Llama a calcularPrecioFinal()
     * y getCategoria(), que son abstractos: en tiempo de ejecución Java decide
     * qué versión usar según el objeto real (polimorfismo dinámico).
     * Las subclases pueden sobrescribirlo para agregar sus datos propios.
     */
    public String mostrarInfo() {
        return String.format("[%s] %s - %s | Precio base: $%.2f | Precio final: $%.2f | Stock: %d",
                codigo, getCategoria(), nombre, precioBase, calcularPrecioFinal(), stock);
    }

    /**
     * SOBRECARGA DE MÉTODOS (polimorfismo en tiempo de compilación):
     * existen dos métodos agregarStock con el mismo nombre pero distintos
     * parámetros. El compilador elige cuál usar según los argumentos.
     */
    public void agregarStock(int cantidad) {
        stock += cantidad;
    }

    /** Versión sobrecargada que además registra el motivo del movimiento. */
    public void agregarStock(int cantidad, String motivo) {
        stock += cantidad;
        System.out.println("  Entrada de " + cantidad + " unidades de " + nombre + " (" + motivo + ")");
    }

    /**
     * Registra una venta. Si no hay suficientes unidades lanza una excepción
     * propia (StockInsuficienteException) en lugar de dejar el stock en negativo.
     */
    public void vender(int cantidad) throws StockInsuficienteException {
        if (cantidad > stock) {
            throw new StockInsuficienteException(
                    "No hay stock suficiente de " + nombre + ": se pidieron " + cantidad
                    + " y solo hay " + stock + ".");
        }
        stock -= cantidad;
    }

    // Getters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecioBase() { return precioBase; }
    public int getStock() { return stock; }
}
