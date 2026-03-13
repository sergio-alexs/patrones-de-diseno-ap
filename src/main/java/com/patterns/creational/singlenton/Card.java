package com.patterns.creational.singlenton;

/**
 * Implementación del patrón de diseño Singleton.
 * Este patrón restringe la instanciación de una clase a un único objeto
 * y proporciona un punto de acceso global a esta instancia.
 *
 * Esta implementación utiliza "inicialización perezosa" (lazy initialization),
 * lo que significa que la instancia no se crea hasta que se llama al método getINSTANCE()
 * por primera vez.
 */
public class Card {

    /**
     * La única instancia de la clase. Es 'static' para que sea a nivel de clase
     * y 'private' para que no se pueda acceder directamente desde fuera.
     */
    private static Card INSTANCE;

    private String cardNumber;

    /**
     * El constructor es privado para evitar la instanciación directa
     * con el operador 'new' desde fuera de la clase.
     * Este es un pilar fundamental del patrón Singleton.
     */
    private Card(){

    }

    /**
     * Punto de acceso global y público a la única instancia de la clase.
     * La palabra clave 'synchronized' hace que el método sea "thread-safe" (seguro en hilos).
     * Previene una condición de carrera donde dos hilos podrían intentar crear la instancia
     * al mismo tiempo, lo que rompería el patrón.
     *
     * @return La única instancia (singleton) de la clase Card.
     */
    public static synchronized Card getINSTANCE(){
        if(INSTANCE == null){
            INSTANCE = new Card();
        }
        return INSTANCE;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }
}
