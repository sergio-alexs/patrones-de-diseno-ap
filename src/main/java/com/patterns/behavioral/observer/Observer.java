package com.patterns.behavioral.observer;

/**
 * Representa la interfaz del "Observador" (Observer).
 * Declara el método de actualización (update) que será llamado por el "Sujeto"
 * cuando ocurra un cambio de estado.
 */
public interface Observer {

    /**
     * El método que el Sujeto llama para notificar al observador sobre un cambio.
     * @param semaforo El objeto de estado que contiene la información del cambio.
     */
    void update(Semaforo semaforo);
}
