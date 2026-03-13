package com.patterns.behavioral.state;

/**
 * Representa la interfaz "Estado" (State).
 * Define una interfaz común para todos los estados concretos. Cada estado
 * manejará la misma acción (alert) de una manera diferente.
 */
public interface MobileAlertState {

    /**
     * Define la acción que se ejecutará cuando el contexto esté en este estado.
     * @param context La referencia al objeto "Contexto", que permite a los
     *                estados cambiar el estado actual del contexto.
     */
    void alert(MobileAlertStateContext context);
}
