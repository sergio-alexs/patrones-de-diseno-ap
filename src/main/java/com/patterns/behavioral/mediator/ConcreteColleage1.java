package com.patterns.behavioral.mediator;

/**
 * Representa un "Colega Concreto" (Concrete Colleague).
 * Implementa la comunicación a través del Mediador.
 */
public class ConcreteColleage1 extends Colleage {

    public ConcreteColleage1(Mediator mediator){
        super(mediator);
    }

    /**
     * Al enviar un mensaje, este colega se lo pasa a su mediador
     * para que él se encargue de la entrega.
     * @param message El mensaje a enviar.
     */
    @Override
    public void send(String message) {
        mediator.send(message, this);
    }

    /**
     * Define el comportamiento específico de este colega cuando
     * recibe un mensaje del mediador.
     * @param message El mensaje recibido.
     */
    @Override
    public void messageReceived(String message) {
        System.out.println("Colega1 ha recibido el siguiente mensaje: " + message);
    }
}
