package com.patterns.structural.flyweight;

/**
 * Representa otro "Flyweight Concreto" (Concrete Flyweight).
 * En este caso, representa a un tipo de enemigo "Soldado" (Private).
 * Al igual que Detective, sus instancias son compartidas.
 */
public class Private implements Enemy {

    private String weapon; // Estado extrínseco.
    private final String LIFE; // Estado intrínseco.

    /**
     * El constructor inicializa el estado intrínseco (compartido).
     */
    public Private(){
        LIFE = "200";
    }

    /**
     * Asigna el arma, que es un estado extrínseco.
     * @param weapon El arma que usará el enemigo.
     */
    @Override
    public void setWeapon(String weapon) {
        this.weapon = weapon;
        System.out.println("El arma del soldado es: " + weapon);
    }

    /**
     * Muestra los puntos de vida (estado intrínseco).
     */
    @Override
    public void lifePoints() {
        System.out.println("La vida de un soldado son: " + LIFE);
    }
}
