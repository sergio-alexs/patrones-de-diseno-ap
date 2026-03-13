package com.patterns.creational.prototype;

import java.util.HashMap;
import java.util.Map;

/**
 * Actúa como un "Gestor de Prototipos" (Prototype Manager) o "Registro" (Registry).
 * Su función es almacenar un conjunto de prototipos listos para ser clonados.
 * El cliente, en lugar de crear objetos desde cero, solicita a esta "fábrica"
 * un clon de un prototipo ya existente y pre-configurado.
 */
public class PrototypeFactory {

    /**
     * Clase de utilidad para definir constantes de los tipos de tarjeta.
     * Ayuda a evitar el uso de cadenas de texto literales ("magic strings")
     * al solicitar un prototipo.
     */
    public static class CartType{ // Nota: El nombre "Cart" podría ser "Card".
        public static final String VISA = "visa";
        public static final String AMEX = "amex";
    }

    // Un mapa para almacenar los prototipos. La clave es el tipo y el valor es el objeto prototipo.
    private static Map<String, PrototypeCard> prototypes = new HashMap<>();

    /**
     * Carga las instancias iniciales de los prototipos en el registro.
     * Este método se debe llamar una vez al inicio para tener los prototipos
     * base listos para ser clonados.
     */
    public static void loadCard(){
        // Crea y configura el prototipo para la tarjeta Visa.
        Visa visa = new Visa();
        visa.setName("Esta tarjeta es Visa con numero 0000");
        prototypes.put(CartType.VISA, visa);

        // Crea y configura el prototipo para la tarjeta Amex.
        Amex amex = new Amex();
        amex.setName("Esta tarjeta es Amex con numero 0000");
        prototypes.put(CartType.AMEX, amex);
    }

    /**
     * Obtiene una nueva instancia clonando el prototipo solicitado.
     * Este es el método que el cliente usa para obtener nuevos objetos.
     *
     * @param tipo El tipo de prototipo a clonar (usando las constantes de {@link CartType}).
     * @return Un nuevo objeto que es una copia exacta del prototipo.
     * @throws CloneNotSupportedException si el prototipo no soporta la clonación.
     */
    public static PrototypeCard getInstance(final String tipo) throws CloneNotSupportedException{
        return prototypes.get(tipo).clone();
    }
}
