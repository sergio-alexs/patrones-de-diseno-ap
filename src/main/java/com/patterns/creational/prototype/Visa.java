package com.patterns.creational.prototype;

/**
 * Representa un "Prototipo Concreto" (Concrete Prototype).
 * Implementa la interfaz PrototypeCard, lo que le permite ser clonado.
 */
public class Visa implements PrototypeCard {

    private String name; // Atributo de ejemplo para la tarjeta Visa.

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Implementación del método de ejemplo para mostrar la identidad de la tarjeta.
     */
    @Override
    public void getCard() {
        System.out.println("Esto es una tarjeta Visa");
    }

    /**
     * Implementa la clonación del objeto.
     * En este caso, realiza una clonación superficial (shallow copy) llamando a super.clone().
     * El mensaje en la consola es para demostrar que este método específico está siendo invocado.
     *
     * @return un nuevo objeto Visa que es una copia del actual.
     * @throws CloneNotSupportedException si la clase padre (Object) no soporta la clonación.
     */
    @Override
    public PrototypeCard clone() throws CloneNotSupportedException {
        System.out.println("Clonando tarjeta visa...");
        return (Visa) super.clone();
    }
}
