package com.patterns.creational.abstractfactory;

/**
 * Define la interfaz para una Fábrica Abstracta (Abstract Factory).
 * Esta interfaz establece el contrato que deben seguir las fábricas concretas.
 * Su propósito es permitir la creación de familias de objetos relacionados o
 * dependientes sin necesidad de especificar sus clases concretas.
 *
 * @param <T> El tipo de objeto genérico que las fábricas concretas podrán crear.
 */
public interface AbstractFactory<T> {

    /**
     * Define el método para crear un objeto del tipo T.
     * Las fábricas concretas implementarán este método para instanciar
     * el objeto específico que les corresponde.
     *
     * @param type Un identificador (String) que permite a la fábrica decidir
     *             qué tipo de objeto concreto debe crear.
     * @return Una nueva instancia del objeto creado, del tipo T.
     */
    T create(String type);
}
