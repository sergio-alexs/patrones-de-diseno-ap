package com.patterns.structural.flyweight;

/**
 * Representa un "Flyweight Concreto" (Concrete Flyweight).
 * Esta es una de las clases de objetos compartidos. Una instancia de esta clase
 * puede ser usada por múltiples "enemigos" en el juego para ahorrar memoria.
 */
public class Detective implements Enemy {

    private String weapon; // Este es un estado extrínseco.
    private final String LIFE; // Este es el estado intrínseco, es inmutable y compartido.

    /**
     * El constructor inicializa el estado intrínseco que será compartido.
     */
    public Detective(){
        LIFE = "1000";
    }

    /**
     * Asigna el arma, que es un estado extrínseco (depende del contexto).
     * @param weapon El arma que usará el enemigo en un momento dado.
     */
    @Override
    public void setWeapon(String weapon) {
        this.weapon = weapon;
        System.out.println("El arma del detective es: " + weapon);
    }

    /**
     * Muestra los puntos de vida, que es el estado intrínseco (compartido).
     */
    @Override
    public void lifePoints() {
        System.out.println("La vida de un detective es: " + LIFE);
    }
}
