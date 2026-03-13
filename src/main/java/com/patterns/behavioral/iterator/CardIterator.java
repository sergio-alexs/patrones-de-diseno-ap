package com.patterns.behavioral.iterator;

/**
 * Representa el "Iterador Concreto" (Concrete Iterator).
 * Implementa la interfaz del iterador y mantiene el estado de la iteración,
 * es decir, la posición actual en la colección.
 */
public class CardIterator implements Iterator {

    private Card[] cards;
    private int position;

    public CardIterator(Card[] cards){
        this.cards = cards;
        this.position = 0;
    }

    /**
     * Comprueba si la posición actual está dentro de los límites del array.
     */
    @Override
    public boolean hasNext() {
        return position < cards.length;
    }

    /**
     * Devuelve el elemento actual y avanza la posición al siguiente.
     */
    @Override
    public Object next() {
        return cards[position++];
    }

    /**
     * Devuelve el elemento en la posición actual sin mover el cursor.
     */
    @Override
    public Object currentItem() {
        return cards[position];
    }
}
