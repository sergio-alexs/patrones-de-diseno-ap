package com.patterns.structural.flyweight;

import java.util.HashMap;

/**
 * Representa la "Fábrica de Flyweights" (Flyweight Factory).
 * Su responsabilidad es crear y gestionar los objetos flyweight, asegurando que
 * sean compartidos correctamente.
 * Mantiene un pool de flyweights y devuelve uno existente si ya fue creado,
 * o crea uno nuevo si no es el caso.
 */
public class EnemyFactory {

    private static HashMap<String, Enemy> enemigos = new HashMap<>();

    /**
     * Devuelve un objeto Flyweight (un enemigo).
     *
     * @param type El tipo de enemigo solicitado ("Private" o "Detective").
     * @return Una instancia compartida del enemigo. Si no existe, se crea una nueva,
     *         se almacena en el pool y luego se devuelve.
     */
    public static Enemy getEnemy(String type){
        Enemy enemy = null;

        // Comprueba si un flyweight de este tipo ya ha sido creado.
        if(enemigos.containsKey(type)){
            // Si existe, se reutiliza la instancia existente del pool.
            enemy = enemigos.get(type);
        } else {
            // Si no existe, se crea un nuevo flyweight según el tipo.
            switch (type){
                case "Private":
                    System.out.println("Soldado ha sido creado");
                    enemy = new Private();
                    break;
                case "Detective":
                    System.out.println("Detective ha sido creado");
                    enemy = new Detective();
                    break;
                default:
                    System.out.println("No se ha creado enemigo");
            }
            // El nuevo flyweight se añade al pool para futuras peticiones.
            enemigos.put(type, enemy);
        }
        return enemy;
    }
}
