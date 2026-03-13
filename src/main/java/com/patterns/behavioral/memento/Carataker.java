package com.patterns.behavioral.memento;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa el "Conserje" o "Vigilante" (Caretaker).
 * (Nota: el nombre de la clase tiene una errata, debería ser "Caretaker").
 * Es responsable de guardar los "Recuerdos" (Mementos).
 * No debe operar ni examinar el contenido de un Memento. Solo lo almacena
 * para que el Originador pueda recuperarlo más tarde.
 */
public class Carataker {

    private List<ArticleMemento> estados = new ArrayList<>();

    /**
     * Añade un nuevo Memento a la lista (guarda un nuevo estado).
     * @param memento El estado a guardar.
     */
    public void addMemento(ArticleMemento memento){
        estados.add(memento);
    }

    /**
     * Recupera un Memento de una posición específica en la historia.
     * @param index El índice del estado a recuperar.
     * @return El Memento guardado en esa posición.
     */
    public ArticleMemento getMemento(int index){
        return estados.get(index);
    }
}
