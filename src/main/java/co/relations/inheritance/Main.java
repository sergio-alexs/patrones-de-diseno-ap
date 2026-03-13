package co.relations.inheritance;

/**
 * Clase principal que demuestra el concepto de Herencia (Inheritance).
 *
 * ## 1. Herencia (Inheritance) - "Es un" (Is-a)
 * Es la relación más fuerte entre clases. Indica que una clase secundaria (hija) es una
 * versión especializada de una clase principal (padre).
 * La hija hereda todos los atributos y métodos del padre y puede añadir los suyos propios.
 *
 * ```mermaid
 * classDiagram
 *      class Animal {
 *          +comer()
 *      }
 *      class Perro {
 *          +ladrar()
 *      }
 *      Animal <|-- Perro : Extiende
 * ```
 */
 // Clase pública Main que contiene el método principal
public class Main {

    /**
     * Método principal para ejecutar el ejemplo de Herencia.
     * Crea una instancia de la subclase (Perro) y demuestra cómo puede
     * utilizar tanto métodos heredados como propios.
     * @param args Argumentos de la línea de comandos (no utilizados).
     */
    // Método público estático que no devuelve valor, punto de entrada del programa
    public static void main(String[] args) {
        // Crea una nueva instancia de Perro
        Perro perro = new Perro();
        // Llama al método comer heredado de Animal
        perro.comer(); // Método heredado de Animal
        // Llama al método ladrar propio de Perro
        perro.ladrar(); // Método propio de Perro
    }
}
