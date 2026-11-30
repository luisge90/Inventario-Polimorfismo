package inventario;

/**
 * Excepción propia del sistema. HEREDA de Exception, por lo que es una
 * excepción verificada: quien llame a vender() debe manejarla con try/catch.
 */
public class StockInsuficienteException extends Exception {

    public StockInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
