package com.patterns.behavioral.mediator;

/**
 * Representa la interfaz del "Mediador" (Mediator).
 * Declara una interfaz para la comunicación entre objetos "Colega" (Colleague).
 * Los colegas usarán esta interfaz para enviarse mensajes, en lugar de
 * comunicarse directamente entre ellos.
 */
public interface Mediator {

    /**
     * Envía un mensaje a otros colegas. El mediador concreto decidirá cómo
     * y a quién se enruta el mensaje.
     * @param message El mensaje a enviar.
     * @param colleage El colega que envía el mensaje.
     */
    void send(String message, Colleage colleage);
}
