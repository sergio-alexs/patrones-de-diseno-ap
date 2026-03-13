package co.relations.association.aggregation;

/**
 * Representa una de las "Partes" en una relación de Agregación.
 * Un Profesor es una entidad independiente que puede ser parte de un Departamento.
 * Su ciclo de vida es independiente del Departamento.
 */
public class Profesor {

    private String nombre;

    public Profesor(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Simula la acción de enseñar del profesor.
     */
    public void ensenar() {
        System.out.println(nombre + " está enseñando.");
    }

}
