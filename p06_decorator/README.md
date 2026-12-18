# Decorator (Estructural)

**Problema:** Para combinar extras (fuego, veneno, hielo) se crea una subclase por cada combinación: explosión de clases.

**Idea:** Cada extra es una clase que envuelve al objeto original, tiene su misma interfaz y le suma comportamiento. Se apilan en ejecución.

## UML (versión buena)

```mermaid
classDiagram
    class Jugador {
        <<interface>>
        +atacar() String
    }
    class JugadorBasico {
        +atacar() String
    }
    class JugadorDecorator {
        <<abstract>>
        #Jugador envuelto
    }
    class ConFuego {
        +atacar() String
    }
    class ConVeneno {
        +atacar() String
    }
    Jugador <|.. JugadorBasico
    Jugador <|.. JugadorDecorator
    JugadorDecorator o-- Jugador : envuelve 1
    JugadorDecorator <|-- ConFuego
    JugadorDecorator <|-- ConVeneno
```

## Lado malo vs. lado bueno

| Principio | `malo/` (sin patrón, sin SOLID) | `bueno/` (con patrón y SOLID) |
|---|---|---|
| SRP | La lógica de cada poder se repite en varias clases | Una clase por poder |
| OCP | Un poder nuevo multiplica las subclases | Un poder nuevo = una clase `ConHielo` |
| DIP | Todo hereda de una clase concreta | Todo depende de `Jugador` |

## Pros

- Combina extras en ejecución sin clases combinadas.
- Una clase por extra.

## Contras

- Muchas capas cuestan de depurar.
- Sacar un decorador del medio de la pila es difícil.

## Cambio en vivo

Agregar `class ConHielo extends JugadorDecorator` y apilarla: `new ConHielo(new ConFuego(j))`.

## Cómo correrlo

```sh
cd p06_decorator/malo  && java DecoratorM.java
cd p06_decorator/bueno && java DecoratorB.java
```
