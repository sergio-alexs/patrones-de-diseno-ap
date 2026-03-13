package co.relations.inheritance;

/**
 * Representa la subclase (o clase hija) en una relación de Herencia.
 * Un Perro "ES UN" Animal, lo que significa que hereda las propiedades
 * y comportamientos de la clase Animal y puede añadir los suyos propios.
 */
 // Clase pública Perro que hereda de Animal usando 'extends'
public class Perro extends Animal {

    /**
     * Define un comportamiento específico de los perros.
     */
    // Método público que no devuelve valor (void) llamado ladrar
    public void ladrar() {
        // Imprime el sonido que hace un perro
        System.out.println("Guau guau!");
    }
}