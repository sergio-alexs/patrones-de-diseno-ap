package com.patterns.structural.proxy;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa el "Proxy".
 * En este caso, es un "Proxy de Protección" que controla el acceso al "Sujeto Real".
 * Implementa la misma interfaz que el Sujeto Real para que el cliente no note la diferencia.
 */
public class ProxyInternet implements Internet {

    // El proxy mantiene una referencia al Sujeto Real.
    private Internet internet = new AccessToInternet();

    // Lista de URLs prohibidas para el control de acceso.
    private static List<String> bannedUrl;

    // Bloque estático para inicializar la lista de URLs prohibidas una sola vez.
    static {
        bannedUrl = new ArrayList<>();
        bannedUrl.add("twitter.com");
        bannedUrl.add("facebook.com");
        bannedUrl.add("google.com");
    }

    /**
     * Implementación del método de conexión.
     * Aquí es donde el proxy añade su lógica de control.
     * @param url La URL a la que se intenta conectar.
     * @throws Exception Si la URL está en la lista de sitios prohibidos.
     */
    @Override
    public void connectTo(String url) throws Exception {
        // Lógica de control de acceso:
        if(bannedUrl.contains(url)){
            // Si la URL está prohibida, lanza una excepción y no llama al Sujeto Real.
            throw new Exception("URL bloqueada - Acceso Denegado - Consulta con tu administrador");
        }
        // Si el acceso está permitido, delega la llamada al Sujeto Real para que haga el trabajo.
        internet.connectTo(url);
    }
}
