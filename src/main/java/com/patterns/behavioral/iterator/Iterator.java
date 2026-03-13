package com.patterns.behavioral.iterator;

/**
 * Representa la interfaz "Iterador" (Iterator).
 * Proporciona los métodos necesarios para recorrer una colección de elementos
 * secuencialmente, sin exponer su estructura interna.
 * (Nota: Esta es una implementación propia del patrón, no se usa java.util.Iterator).
 */
public interface Iterator {

    /**
     * Comprueba si hay más elementos en la colección para iterar.
     * @return true si hay más elementos, false en caso contrario.
     */
    boolean hasNext();

    /**
     * Devuelve el siguiente elemento en la colección y avanza el iterador.
     * @return el siguiente objeto en la iteración.
     */
    Object next();

    /**
     * Devuelve el elemento actual sin avanzar el iterador.
     * @return el objeto en la posición actual del iterador.
     */
    Object currentItem();
}
