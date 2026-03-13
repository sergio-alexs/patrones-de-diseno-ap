package com.patterns.behavioral.iterator;

/**
 * Representa la interfaz "Agregado" (Aggregate).
 * Declara la interfaz para crear un objeto "Iterador" (Iterator).
 * Las clases que implementen esta interfaz serán las colecciones sobre las
 * que se podrá iterar.
 */
public interface List {

    /**
     * Método de fábrica para obtener un iterador para la colección.
     * @return una nueva instancia de un iterador.
     */
    Iterator iterator();
}
