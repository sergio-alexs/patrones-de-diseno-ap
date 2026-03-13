package com.patterns.behavioral.observer;

/**
 * Representa otro "Observador Concreto" (Concrete Observer).
 * En este caso, un Peatón que reacciona de forma opuesta al Coche
 * ante los cambios del semáforo.
 */
public class Peaton implements Observer {

    /**
     * Implementación del método de actualización para el Peatón.
     * @param semaforo El objeto de estado que contiene la nueva información.
     */
    @Override
    public void update(Semaforo semaforo) {
        if(semaforo.status.equals("ROJO_COCHE")){
            // Si el semáforo de coches está en rojo, el de peatones está en verde.
            System.out.println("Semáforo en Verde para Peatón: -> Peatón SÍ puede pasar.");
        } else {
            // Si el semáforo de coches está en cualquier otro estado, el de peatones está en rojo.
            System.out.println("Semáforo en Rojo para Peatón: -> Peatón NO puede pasar.");
        }
    }
}
