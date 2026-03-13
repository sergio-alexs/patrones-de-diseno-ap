package com.patterns.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa el "Sujeto Concreto" (Concrete Subject).
 * Esta clase mantiene el estado y una lista de observadores.
 * Implementa los métodos para agregar, eliminar y notificar a los observadores.
 */
public class MessagePublisher implements Subject {

    private List<Observer> observers = new ArrayList<>();

    /**
     * Registra un nuevo observador en la lista.
     * @param o El observador a adjuntar.
     */
    @Override
    public void attach(Observer o) {
        observers.add(o);
    }

    /**
     * Elimina un observador de la lista.
     * @param o El observador a desasociar.
     */
    @Override
    public void dettach(Observer o) {
        observers.remove(o);
    }

    /**
     * Notifica a todos los observadores registrados llamando a su método 'update'.
     * @param semaforo El objeto de estado con la información del cambio.
     */
    @Override
    public void notifyUpdate(Semaforo semaforo) {
        for(Observer o: observers){
            o.update(semaforo);
        }
    }
}
