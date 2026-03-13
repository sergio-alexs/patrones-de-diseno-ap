package com.patterns.behavioral.memento;

/**
 * Representa el "Originador" (Originator).
 * Es el objeto cuyo estado queremos guardar y restaurar.
 * Es responsable de:
 * 1. Crear un "Recuerdo" (Memento) que contiene una instantánea de su estado interno.
 * 2. Usar un "Recuerdo" para restaurar su estado interno.
 */
public class Article {

    private String autor;
    private String text;

    public Article(String autor, String text){
        this.autor = autor;
        this.text = text;
    }

    /**
     * Crea un objeto Memento y guarda el estado actual del artículo en él.
     * @return Un nuevo ArticleMemento con el estado actual.
     */
    public ArticleMemento createMemento(){
        return new ArticleMemento(autor, text);
    }

    /**
     * Restaura el estado del artículo a partir de un objeto Memento.
     * @param memento El Memento que contiene el estado al que se debe restaurar.
     */
    public void restoreMemento(ArticleMemento memento){
        this.autor = memento.getAutor();
        this.text = memento.getText();
    }


    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
