package com.patterns.structural.proxy;

/**
 * Representa la interfaz del "Sujeto" (Subject).
 * Define la interfaz común para el "Sujeto Real" (RealSubject) y el "Proxy".
 * Esto permite que el cliente pueda tratar al Proxy exactamente como si fuera
 * el objeto real.
 */
public interface Internet {

    /**
     * Define la operación que tanto el Sujeto Real como el Proxy implementarán.
     * @param url La URL a la que se intentará conectar.
     * @throws Exception Si la conexión falla o es bloqueada.
     */
    void connectTo(String url) throws Exception;
}
