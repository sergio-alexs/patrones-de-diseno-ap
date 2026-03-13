package co.relations.dependency;

/**
 * Representa un objeto del que otra clase puede "depender".
 * En una relación de dependencia, una clase utiliza otra clase para
 * realizar alguna tarea. El ciclo de vida de este objeto es independiente
 * de la clase que lo usa.
 */
 // Clase pública Cuchillo
public class Cuchillo {

    /**
     * Simula la acción de cortar.
     */
    // Método público que simula cortar
    public void cortar() {
        // Imprime mensaje de cortar
        System.out.println("Cortando ingredientes...");
    }
}
