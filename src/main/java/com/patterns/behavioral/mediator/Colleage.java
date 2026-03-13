package com.patterns.behavioral.mediator;

/**
 * Representa la clase abstracta "Colega" (Colleague).
 * (Nota: el nombre de la clase tiene una errata, debería ser "Colleague").
 * Cada colega conoce a su objeto mediador, pero no a los otros colegas.
 */
public abstract class Colleage {
    protected Mediator mediator;

    public Colleage(Mediator mediator){
        this.mediator = mediator;
    }

    /**
     * Envía un mensaje a través del mediador.
     * @param message El mensaje a enviar.
     */
    public abstract void send(String message);

    /**
     * Método que el mediador llamará para notificar a este colega
     * que ha recibido un mensaje.
     * @param message El mensaje recibido.
     */
    public abstract void messageReceived(String message);
}
