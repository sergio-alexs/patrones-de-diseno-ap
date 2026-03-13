package com.patterns.structural.proxy;

/**
 * Representa el "Sujeto Real" (RealSubject).
 * Esta es la clase que realiza el trabajo real y costoso. El Proxy
 * puede retrasar la creación o controlar el acceso a esta clase.
 */
public class AccessToInternet implements Internet {

    /**
     * Implementación de la operación real. En un caso de uso real,
     * esta podría ser una operación pesada (ej. una llamada de red).
     * @param url La URL a la que se conecta.
     */
    @Override
    public void connectTo(String url) throws Exception {
        System.out.println("Conectando a: " + url);
    }
}
