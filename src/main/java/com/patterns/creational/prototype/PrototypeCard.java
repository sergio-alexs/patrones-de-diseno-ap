package com.patterns.creational.prototype;

/**
 * Representa la interfaz del "Prototipo" (Prototype).
 * Define la interfaz para clonarse a sí mismo. Las clases que implementen
 * esta interfaz podrán ser utilizadas como plantillas para crear nuevos objetos.
 *
 * Se extiende la interfaz {@link Cloneable} como una convención en Java para
 * indicar que los objetos son clonables.
 */
public interface PrototypeCard extends Cloneable {

    /**
     * Método de ejemplo para mostrar la información de la tarjeta.
     * No es parte formal del patrón Prototype, pero sirve para diferenciar los objetos.
     */
    void getCard();

    /**
     * Declara el método de clonación.
     * Este es el método clave del patrón Prototype. Las clases concretas
     * proporcionarán la implementación de clonación.
     *
     * @return una copia (clon) de la instancia actual.
     * @throws CloneNotSupportedException si la clonación no es posible.
     */
    PrototypeCard clone() throws CloneNotSupportedException;
}
