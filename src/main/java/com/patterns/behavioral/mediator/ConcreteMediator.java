package com.patterns.behavioral.mediator;

/**
 * Representa el "Mediador Concreto" (Concrete Mediator).
 * Implementa la lógica centralizada de comunicación y enrutamiento de mensajes
 * entre los diferentes "Colegas" (Colleagues). Conoce a todos los colegas y
 * se encarga de dirigir la comunicación.
 */
public class ConcreteMediator implements Mediator {

    private ConcreteColleage1 user1;
    private ConcreteColleage2 user2;

    /**
     * Registra el Colega 1 en el mediador.
     * @param colleage1 El objeto Colega 1.
     */
    public void setUser1(ConcreteColleage1 colleage1){
        user1 = colleage1;
    }

    /**
     * Registra el Colega 2 en el mediador.
     * @param colleage2 El objeto Colega 2.
     */
    public void setUser2(ConcreteColleage2 colleage2){
        user2 = colleage2;
    }

    /**
     * Lógica de enrutamiento de mensajes.
     * El mediador recibe un mensaje de un colega y decide a quién enviarlo.
     * @param message El mensaje a enviar.
     * @param colleage El colega que envía el mensaje.
     */
    @Override
    public void send(String message, Colleage colleage) {
        if(colleage == user1){
            // Si el mensaje es del Colega 1, se lo envía al Colega 2.
            user2.messageReceived(message);
        } else if(colleage == user2){
            // Si el mensaje es del Colega 2, se lo envía al Colega 1.
            user1.messageReceived(message);
        }
    }
}
