package com.patterns.creational.builder;

/**
 * Representa el "Producto" a construir. En este caso, una Tarjeta.
 * Esta clase utiliza el patrón de diseño Builder para su construcción.
 * El constructor es privado para forzar que su instanciación sea únicamente a través
 * de la clase anidada estática CardBuilder.
 * Sus atributos son 'final', lo que la convierte en una clase inmutable una vez construida.
 */
public class Card {

    private final String cardType;  // Tipo de tarjeta (ej. "VISA")
    private final String number;    // Número de la tarjeta
    private final String name;      // Nombre del titular
    private final int expires;      // Año de expiración
    private final boolean credit;   // Indica si es de crédito

    /**
     * Constructor privado que solo puede ser invocado por el Builder.
     * Asigna los valores desde el builder al objeto Card final.
     * @param builder El objeto builder que contiene todos los datos para la creación.
     */
    private Card(CardBuilder builder){
        this.cardType = builder.cardType;
        this.number = builder.number;
        this.name = builder.name;
        this.expires = builder.expires;
        this.credit = builder.credit;
    }

    // --- Getters para acceder a los atributos inmutables de la tarjeta ---

    public String getCardType() {
        return cardType;
    }

    public String getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }

    public int getExpires() {
        return expires;
    }

    public boolean isCredit() {
        return credit;
    }

    @Override
    public String toString() {
        return "Card: " + cardType + " " + number + " " + expires + " " + name + " " + credit;
    }

    /**
     * Representa el "Builder". Es una clase interna estática para construir objetos de tipo Card.
     * Permite una construcción de objetos complejos paso a paso, de forma legible y flexible,
     * y facilita la creación de objetos inmutables.
     */
    public static class CardBuilder{
        // Atributos obligatorios: se piden en el constructor del Builder.
        private final String cardType;
        private final String number;

        // Atributos opcionales: se asignan mediante métodos setter fluidos.
        private String name;
        private int expires;
        private boolean credit;

        /**
         * Constructor del Builder que recibe los atributos obligatorios.
         * @param cardType El tipo de la tarjeta (ej. "VISA").
         * @param number El número de la tarjeta.
         */
        public CardBuilder(String cardType, String number){
            this.cardType = cardType;
            this.number = number;
        }

        /**
         * Establece el nombre del titular (atributo opcional).
         * @param name El nombre del titular.
         * @return La misma instancia del Builder para permitir el encadenamiento de métodos (interfaz fluida).
         */
        public CardBuilder name(String name){
            this.name = name;
            return this;
        }

        /**
         * Establece el año de expiración (atributo opcional).
         * @param expires El año de expiración.
         * @return La misma instancia del Builder para permitir el encadenamiento de métodos (interfaz fluida).
         */
        public CardBuilder expires(int expires){
            this.expires = expires;
            return this;
        }

        /**
         * Establece si la tarjeta es de crédito (atributo opcional).
         * @param credit true si es de crédito, false en caso contrario.
         * @return La misma instancia del Builder para permitir el encadenamiento de métodos (interfaz fluida).
         */
        public CardBuilder credit(boolean credit){
            this.credit = credit;
            return this;
        }

        /**
         * Método final que construye y devuelve el objeto "Producto" (Card).
         * Este es el último método que se debe llamar en la cadena de construcción.
         * Llama al constructor privado de la clase Card, pasándose a sí mismo como argumento.
         * @return Una nueva instancia inmutable de Card.
         */
        public Card build(){
            return new Card(this);
        }
    }
}
