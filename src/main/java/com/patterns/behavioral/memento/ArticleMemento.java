package com.patterns.behavioral.memento;

/**
 * Representa el "Recuerdo" (Memento).
 * Este objeto almacena el estado interno del "Originador" (Article).
 * El Memento debe ser inmutable o al menos proteger su estado de accesos
 * externos que no sean del Originador.
 *
 * Nota: En una implementación estricta, los métodos 'get' podrían tener
 * acceso de paquete (package-private) o no existir, para asegurar que solo
 * el Originador (que está en el mismo paquete) pueda acceder al estado.
 * El "Conserje" (Caretaker) solo debería poder guardar el Memento, no leerlo.
 */
public class ArticleMemento {

    private final String autor; // Inmutable para mayor seguridad
    private final String text;  // Inmutable para mayor seguridad

    public ArticleMemento(String autor, String text){
        this.autor = autor;
        this.text = text;
    }

    public String getAutor() {
        return autor;
    }

    public String getText() {
        return text;
    }
}
