package com.patterns.structural.flyweight;

/**
 * Representa la interfaz "Flyweight".
 * Declara las operaciones que los flyweights concretos deben implementar.
 * Estas operaciones deben poder recibir y usar el "estado extrínseco"
 * (el que es único para cada llamada y no se almacena en el flyweight).
 */
public interface Enemy {

    /**
     * Este método es un ejemplo de una operación que utiliza un estado
     * que debería ser extrínseco.
     * Nota: En un diseño de Flyweight puro, el estado extrínseco (como el arma,
     * que puede ser diferente para cada enemigo en un momento dado) no se "setea"
     * en el flyweight, sino que se pasa como parámetro en la operación,
     * ej: 'attackWith(String weapon)'. Esto asegura que el flyweight sea inmutable y compartible.
     *
     * @param weapon El arma asignada (estado extrínseco).
     */
    void setWeapon(String weapon);

    /**
     * Esta operación representa el uso del "estado intrínseco" (el que es
     * compartido e inmutable, como los puntos de vida base de un tipo de enemigo).
     */
    void lifePoints();
}
