package co.relations.inheritance;

/**
 * Representa la clase base (o clase padre) en una relación de Herencia.
 * La Herencia es una relación "es un" (is-a) donde una clase (subclase)
 * adquiere las propiedades y comportamientos de otra clase (superclase).
 */
public class Animal {

    /**
     * Define un comportamiento básico para todos los animales.
     */
    // Método público que no devuelve valor (void) y se llama comer
   public void comer() {
        // Imprime un mensaje en la consola indicando que el animal come
        System.out.println("Este animal come.");
    }
}
