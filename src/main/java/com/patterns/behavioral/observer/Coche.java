package com.patterns.behavioral.observer;

/**
 * Representa un "Observador Concreto" (Concrete Observer).
 * En este caso, un Coche que reacciona a los cambios de estado del semáforo.
 */
public class Coche implements Observer {

    /**
     * Implementación del método de actualización.
     * Define cómo reacciona el Coche cuando el estado del semáforo cambia.
     * @param semaforo El objeto de estado que contiene la nueva información.
     */
    @Override
    public void update(Semaforo semaforo) {
        if(semaforo.status.equals("ROJO_COCHE")){
            System.out.println("Semáforo en Rojo para Coche: -> Coche NO puede pasar.");
        } else { // Asume VERDE u otro estado
            System.out.println("Semáforo en Verde para Coche: -> Coche SÍ puede pasar.");
        }
    }
}
