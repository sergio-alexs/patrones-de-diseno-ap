# Patrones de Diseño en Java

Este repositorio contiene implementaciones de ejemplo de los patrones de diseño más comunes, siguiendo la clasificación del libro "Design Patterns: Elements of Reusable Object-Oriented Software" de GoF (Gang of Four).

El proyecto está estructurado en Java y utiliza Maven para la gestión de dependencias. Cada patrón se encuentra en su propio paquete para una fácil identificación y estudio.

## Patrones Implementados

### Patrones Creacionales
- **Abstract Factory:** Proporciona una interfaz para crear familias de objetos relacionados o dependientes sin especificar sus clases concretas.
- **Builder:** Separa la construcción de un objeto complejo de su representación, de modo que el mismo proceso de construcción pueda crear diferentes representaciones.
- **Factory Method:** Define una interfaz para crear un objeto, pero deja que sean las subclases quienes decidan qué clase instanciar.
- **Prototype:** Especifica los tipos de objetos a crear mediante la clonación de un prototipo.
- **Singleton:** Asegura que una clase solo tenga una instancia y proporciona un punto de acceso global a ella.

### Patrones Estructurales
- **Adapter:** Convierte la interfaz de una clase en otra interfaz que los clientes esperan.
- **Bridge:** Desacopla una abstracción de su implementación para que ambas puedan variar de forma independiente.
- **Composite:** Compone objetos en estructuras de árbol para representar jerarquías de parte-todo.
- **Decorator:** Agrega responsabilidades adicionales a un objeto de forma dinámica.
- **Facade:** Proporciona una interfaz unificada para un conjunto de interfaces en un subsistema.
- **Flyweight:** Utiliza el uso compartido para soportar grandes cantidades de objetos de grano fino de manera eficiente.
- **Proxy:** Proporciona un sustituto o marcador de posición para otro objeto para controlar el acceso a él.

### Patrones de Comportamiento
- **Chain of Responsibility:** Evita acoplar el emisor de una solicitud a su receptor al dar a más de un objeto la oportunidad de manejar la solicitud.
- **Command:** Encapsula una solicitud como un objeto, permitiendo parametrizar clientes con diferentes solicitudes, encolar o registrar solicitudes y soportar operaciones que se pueden deshacer.
- **Interpreter:** Dado un lenguaje, define una representación para su gramática junto con un intérprete que utiliza la representación para interpretar sentencias en el lenguaje.
- **Iterator:** Proporciona una forma de acceder a los elementos de un objeto agregado secuencialmente sin exponer su representación subyacente.
- **Mediator:** Define un objeto que encapsula cómo interactúa un conjunto de objetos.
- **Memento:** Sin violar la encapsulación, captura y externaliza el estado interno de un objeto para que el objeto pueda ser restaurado a este estado más tarde.
- **Observer:** Define una dependencia de uno a muchos entre objetos para que cuando un objeto cambia de estado, todos sus dependientes sean notificados y actualizados automáticamente.
- **State:** Permite a un objeto alterar su comportamiento cuando su estado interno cambia. El objeto parecerá cambiar su clase.
- **Strategy:** Define una familia de algoritmos, encapsula cada uno y los hace intercambiables.
- **Template Method:** Define el esqueleto de un algoritmo en una operación, difiriendo algunos pasos a las subclases.
- **Visitor:** Representa una operación a realizar sobre los elementos de una estructura de objetos. Permite definir una nueva operación sin cambiar las clases de los elementos sobre los que opera.

## Cómo Construir el Proyecto

Este es un proyecto Maven. Para compilar y empaquetar el código, puedes usar el siguiente comando desde la raíz del proyecto:

```bash
mvn clean install
```
