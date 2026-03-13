package com.patterns.behavioral.iterator;

/**
 * Representa el objeto que se almacena en la colección.
 * Es un simple POJO (Plain Old Java Object) para este ejemplo.
 */
public class Card {

    private String type;

    public Card(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
