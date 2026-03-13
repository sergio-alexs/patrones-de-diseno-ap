package com.patterns.behavioral.observer;

/**
 * Representa un objeto de estado simple.
 * En este ejemplo del patrón Observer, esta clase no es ni el Sujeto ni el
 * Observador, sino simplemente un objeto que contiene la información de estado
 * (el estado del semáforo) que el Sujeto envía a los Observadores cuando
 * ocurre una notificación.
 */
public class Semaforo {

    public String status;

    public Semaforo(String status){
        this.status = status;
    }

    public String getStatus(){
        return status;
    }
}
