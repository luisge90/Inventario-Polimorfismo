# Sistema de Gestión de Inventarios (Polimorfismo en Java)

Proyecto de la Actividad formativa 4 de Programación Orientada a Objetos (UCNL).

Sistema de consola que maneja tres tipos de productos (`Electronico`, `Alimento`, `Ropa`) a partir de la clase abstracta `Producto` y la interfaz `Descontable`, para demostrar herencia, clases abstractas, interfaces, polimorfismo (sobrescritura y sobrecarga) y manejo de excepciones.

## Estructura

```
src/inventario/
├── Producto.java                    Clase abstracta base
├── Descontable.java                 Interfaz para productos con descuento
├── Electronico.java                 Subclase: cargo por garantía extendida
├── Alimento.java                    Subclase: descuento por caducidad
├── Ropa.java                        Subclase: descuento fuera de temporada
├── StockInsuficienteException.java  Excepción propia
└── Main.java                        Programa principal y pruebas
```

## Cómo ejecutarlo

En Eclipse: abrir el proyecto y ejecutar `Main.java` (Run As > Java Application).

Desde terminal:

```
javac -d bin src/inventario/*.java
java -cp bin inventario.Main
```
