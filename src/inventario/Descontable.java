package inventario;

/**
 * Interfaz Descontable.
 *
 * Una interfaz es un "contrato": declara métodos que una clase se compromete a
 * implementar con la palabra reservada "implements". A diferencia de la herencia,
 * una clase puede implementar varias interfaces.
 *
 * No todos los productos tienen descuento, por eso esto no va en la clase
 * Producto. Solo Alimento y Ropa firman este contrato; Electronico no.
 */
public interface Descontable {

    /** Devuelve el porcentaje de descuento que aplica (0.20 = 20 %). */
    double calcularDescuento();
}
