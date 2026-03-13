package com.patterns.creational.abstractfactory;

/**
 * Proveedor de Fábricas, a menudo conocido como "Fábrica de Fábricas" (Factory of Factories).
 * Su responsabilidad es centralizar la creación de las fábricas concretas. El cliente
 * acude a esta clase para obtener la familia de productos que necesita, sin acoplarse
 * directamente a una fábrica concreta.
 */
public class FactoryProvider {

    /**
     * Método estático que devuelve la fábrica concreta apropiada según la elección.
     * Este es el único punto que el cliente necesita conocer para empezar a crear
     * familias de objetos.
     *
     * @param chooseFactory El tipo de fábrica deseada ("Card" o "PaymentMethod").
     * @return Una implementación de AbstractFactory que corresponde a la familia de productos elegida.
     *         Nota: Al igual que en las fábricas, en un caso real sería más robusto lanzar
     *         una excepción si la elección no es válida, en lugar de devolver null.
     */
    public static AbstractFactory getFactory(String chooseFactory){
        if("Card".equals(chooseFactory)){
            return new CardFactory();
        }else if("PaymentMethod".equals(chooseFactory)){
            return new PaymentMethodFactory();
        }
        return null;
    }
}
