package com.patterns.behavioral.mediator;

/**
 * Representa otro "Colega Concreto" (Concrete Colleague).
 */
public class ConcreteColleage2 extends Colleage {

    public ConcreteColleage2(Mediator mediator){
        super(mediator);
    }

    /**
     * Envía un mensaje a través del mediador.
     * @param message El mensaje a enviar.
     */
    @Override
    public void send(String message) {
        mediator.send(message, this);
    }

    /**
     * Define el comportamiento de este colega cuando recibe un mensaje.
     * @param message El mensaje recibido.
     */
    @Override
    public void messageReceived(String message) {
        System.out.println("Colega2 ha recibido el siguiente mensaje: " + message);
    }
}
