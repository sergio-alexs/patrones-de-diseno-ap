package co.relations.association.aggregation;

/**
 * Clase principal que demuestra el concepto de Agregación (Aggregation).
 *
 * ## 4. Agregación (Aggregation) - "Tiene un" (Relación Débil)
 * Es una relación "Todo-Parte" donde la parte puede existir
 * independientemente del todo. Si el objeto principal se destruye,
 * las partes siguen vivas.
 *
 * **Concepto:** Un Departamento de universidad tiene Profesores.
 * Si el Departamento cierra, los Profesores no dejan de existir,
 * se van a otro lado.
 *
 * **UML:** Una línea sólida con un diamante vacío (◇) en el lado del "Todo" (el contenedor).
 *
 * ```mermaid
 * classDiagram
 *      class Departamento {
 *          -List<Profesor> listaProfesores
 *      }
 *      class Profesor {
 *          -String nombre
 *      }
 *      Departamento o-- Profesor : Tiene (débil)
 * ```
 */
public class Main {

    /**
     * Método principal para ejecutar el ejemplo de Agregación.
     * Crea objetos Profesor independientes y los agrega a un Departamento,
     * demostrando que los profesores pueden existir fuera del departamento.
     * @param args Argumentos de la línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        Departamento departamento = new Departamento();

        Profesor profesor1 = new Profesor("Profesor 1");
        Profesor profesor2 = new Profesor("Profesor 2");
        Profesor profesor3 = new Profesor("Profesor 3");

        departamento.agregarProfesor(profesor1);
        departamento.agregarProfesor(profesor2);
        departamento.agregarProfesor(profesor3);

        departamento.listarProfesores();
        departamento.ensenar();

    }
}
