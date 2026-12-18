# Prototype (Creacional)

**Problema:** Para tener copias de un objeto ya configurado, el cliente copia atributo por atributo a mano.

**Idea:** El objeto sabe clonarse: tiene un método `clonar()` que devuelve una copia independiente.

## UML (versión buena)

```mermaid
classDiagram
    class Forma {
        <<interface>>
        +clonar() Forma
        +dibujar() void
    }
    class Circulo {
        -int radio
        -String color
        -int borde
        +clonar() Forma
        +setColor(String) void
        +dibujar() void
    }
    class PrototypeB
    Forma <|.. Circulo
    PrototypeB ..> Forma : pide clonar()
```

## Lado malo vs. lado bueno

| Principio | `malo/` (sin patrón, sin SOLID) | `bueno/` (con patrón y SOLID) |
|---|---|---|
| SRP | El cliente sabe cómo copiar un `Circulo` | El `Circulo` sabe copiarse solo |
| OCP | Un atributo nuevo obliga a arreglar cada copia manual | Solo cambia `clonar()` dentro de la clase |

## Pros

- Copias rápidas de objetos ya configurados.
- El cliente no conoce los atributos internos.
- Sirve igual para cualquier forma nueva.

## Contras

- Hay que cuidar la copia profunda si hay listas u objetos adentro.
- Cada clase tiene que implementar su `clonar()`.

## Cambio en vivo

Agregar `class Cuadrado implements Forma` con su `clonar()`, o una lista de etiquetas copiada con `new ArrayList<>(otra)` (copia profunda).

## Cómo correrlo

```sh
cd p03_prototype/malo  && java PrototypeM.java
cd p03_prototype/bueno && java PrototypeB.java
```
