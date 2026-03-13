# Patrones de Diseño en Java

Este documento organiza las explicaciones de los conceptos de relaciones entre clases y patrones de diseño implementados en el proyecto, enfocadas para principiantes en Java.

## 1. Relaciones entre Clases

### 1.1 Herencia (Inheritance) - "Es un" (Is-a)
- **Descripción**: Relación fuerte donde una subclase hereda atributos y métodos de una superclase.
- **Archivos clave**:
  - `Animal.java`: Clase base con método `comer()`.
  - `Perro.java`: Subclase que extiende `Animal` y añade `ladrar()`.
  - `Main.java`: Demuestra creación de objeto `Perro` y uso de métodos heredados y propios.
- **Conceptos clave**:
  - `extends`: Palabra clave para herencia.
  - Métodos heredados: `comer()` de `Animal`.
  - Métodos propios: `ladrar()` de `Perro`.

### 1.2 Asociación (Association) - "Tiene" (Has-a)
- **Descripción**: Relación general donde objetos conocen o interactúan, pero existen independientemente.
- **Archivos clave**:
  - `Estudiante.java`: Clase con atributos y getters/setters.
  - `Profesor.java`: Clase que tiene una referencia a `Estudiante`.
  - `Main.java`: Crea objetos y los asocia.
- **Conceptos clave**:
  - Atributos de referencia: `private Estudiante estudiante`.
  - Métodos de asociación: `setEstudiante()`, `getEstudiante()`.
  - Interacción: `ensenar()` usa el estudiante asociado.

### 1.3 Dependencia (Dependency) - "Depende de"
- **Descripción**: Relación débil donde una clase usa otra temporalmente, usualmente como parámetro.
- **Archivos clave**:
  - `Cuchillo.java`: Clase independiente con método `cortar()`.
  - `Chef.java`: Clase que depende de `Cuchillo` en método `cocinar()`.
  - `Main.java`: Pasa `Cuchillo` a `Chef`.
- **Conceptos clave**:
  - Parámetros de método: `cocinar(Cuchillo miCuchillo)`.
  - Uso temporal: No almacena el objeto como atributo.

## 2. Patrones de Diseño

### 2.1 Patrones Creacionales
- **Factory Method**: Define interfaz para crear objetos, subclases deciden la clase.
- **Abstract Factory**: Crea familias de objetos relacionados.
- **Builder**: Construye objetos complejos paso a paso.
- **Prototype**: Crea nuevos objetos copiando prototipos.
- **Singleton**: Una sola instancia global.

### 2.2 Patrones Estructurales
- **Adapter**: Convierte interfaces.
- **Bridge**: Desacopla abstracción e implementación.
- **Composite**: Estructuras árbol parte-todo.
- **Decorator**: Añade responsabilidades dinámicamente.
- **Facade**: Interfaz unificada para subsistemas.
- **Flyweight**: Comparte objetos para eficiencia.
- **Proxy**: Controla acceso a objetos.

### 2.3 Patrones de Comportamiento
- **Chain of Responsibility**: Pasa solicitudes por cadena de manejadores.
- **Command**: Encapsula solicitudes como objetos.
- **Interpreter**: Interpreta lenguajes.
- **Iterator**: Accede elementos secuencialmente.
- **Mediator**: Centraliza comunicación.
- **Memento**: Guarda/restaura estado.
- **Observer**: Notifica cambios a suscriptores.
- **State**: Cambia comportamiento según estado.
- **Strategy**: Algoritmos intercambiables.
- **Template Method**: Esqueleto de algoritmo.
- **Visitor**: Operaciones sobre estructuras.

## Consejos para Principiantes
- **Clases e Interfaces**: `public class` define clases, `public interface` define contratos.
- **Métodos**: `public void metodo()` son públicos y no devuelven valor.
- **Constructores**: `public Clase(param)` inicializan objetos.
- **Atributos**: `private Tipo nombre` encapsulan datos.
- **Herencia**: `extends` para subclases.
- **Referencias**: Atributos pueden referenciar otras clases.
- **Parámetros**: Métodos pueden recibir objetos como parámetros.

Los comentarios en el código explican línea por línea los conceptos básicos de Java y OOP.</content>
<parameter name="filePath">d:\Cursos udemy pro\java\patrones-de-diseno-java\Explicaciones_Organizadas.md