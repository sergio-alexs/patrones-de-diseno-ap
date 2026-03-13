package com.patterns.behavioral.observer;

/**
 * Representa la interfaz del "Sujeto" (Subject) u "Observable".
 * Define los métodos para gestionar suscriptores ("Observadores").
 */
public interface Subject {

    /**
     * Añade un nuevo observador a la lista de suscriptores.
     * @param o El observador a adjuntar.
     */
    void attach(Observer o);

    /**
     * Elimina un observador de la lista de suscriptores.
     * @param o El observador a desasociar.
     */
    void dettach(Observer o);

    /**
     * Notifica a todos los observadores suscritos sobre un cambio de estado.
     * Esta implementación usa un modelo "Push", donde el estado del sujeto
     * (el semáforo) se envía directamente a los observadores.
     * @param semaforo El objeto de estado que ha cambiado.
     */
    void notifyUpdate(Semaforo semaforo);
}
