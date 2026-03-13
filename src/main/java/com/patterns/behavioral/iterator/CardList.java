package com.patterns.behavioral.iterator;

/**
 * Representa el "Agregado Concreto" (Concrete Aggregate).
 * Implementa la interfaz "Agregado" (List) y es la clase de colección
 * sobre la cual queremos iterar.
 */
public class CardList implements List {

    private Card[] cards;

    public CardList(Card[] cards){
        this.cards = cards;
    }

    /**
     * Implementación del método de fábrica para crear un iterador.
     * @return Una nueva instancia de un "Iterador Concreto" (CardIterator)
     *         que sabe cómo recorrer esta colección específica (un array de Cards).
     */
    @Override
    public Iterator iterator() {
        return new CardIterator(cards);
    }
}
