package co.relations.dependency;

/**
 * Clase principal que demuestra el concepto de Dependencia (Dependency).
 *
 * ## 3. Dependencia (Dependency) - "Depende de"
 * Es la relación más débil entre clases. Ocurre cuando una clase usa a otra temporalmente,
 * usualmente como parámetro en un método o como una variable local dentro de un método.
 * La clase principal no almacena a la otra clase como un atributo permanente.
 *
 * **Concepto:** Un Chef usa un Cuchillo para cocinar. El Chef no "tiene" el cuchillo
 * todo el tiempo, solo lo necesita para una acción específica.
 *
 * **UML:** Una línea discontinua (punteada) con una flecha abierta.
 *
 * ```mermaid
 * classDiagram
 *      class Chef {
 *          +cocinar(Cuchillo c)
 *      }
 *      class Cuchillo {
 *          +cortar()
 *      }
 *      Chef ..> Cuchillo : Usa temporalmente
 * ```
 */
 // Clase pública Main
public class Main {

    /**
     * Método principal para ejecutar el ejemplo de Dependencia.
     * Crea un objeto Cuchillo y lo pasa a un Chef para realizar una acción,
     * demostrando el uso temporal de un objeto por otro.
     * @param args Argumentos de la línea de comandos (no utilizados).
     */
    // Método principal estático
    public static void main(String[] args) {
        // Crea una instancia de Cuchillo
        Cuchillo c = new Cuchillo();
        // Crea una instancia de Chef
        Chef chef = new Chef();
        // Pasa el cuchillo al chef para cocinar, mostrando dependencia temporal
        chef.cocinar(c);
    }
}
