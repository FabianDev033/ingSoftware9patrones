# Composite (Estructural)

**Problema:** Un paquete solo puede contener clases sueltas, y el código tiene que preguntar con `instanceof` qué es cada cosa para calcular el precio.

**Idea:** Hoja y compuesto implementan la misma interfaz; el compuesto guarda una lista de esa interfaz, así que puede contener hojas u otros compuestos.

## UML (versión buena)

```mermaid
classDiagram
    class Servicio {
        <<interface>>
        +getPrecio() double
    }
    class Clase {
        -String nombre
        -double precio
        +getPrecio() double
    }
    class Paquete {
        -String nombre
        -double descuento
        -List~Servicio~ hijos
        +agregar(Servicio) void
        +getPrecio() double
    }
    Servicio <|.. Clase
    Servicio <|.. Paquete
    Paquete o-- Servicio : contiene 0..*
```

## Lado malo vs. lado bueno

| Principio | `malo/` (sin patrón, sin SOLID) | `bueno/` (con patrón y SOLID) |
|---|---|---|
| OCP | Un tipo nuevo obliga a tocar el `for` con `instanceof` | Un tipo nuevo implementa `Servicio` y entra solo |
| LSP | `Clase` y `Paquete` no se pueden intercambiar | Cualquier `Servicio` reemplaza a otro |
| DIP | La lista es de `Object` y de clases concretas | La lista es de `Servicio` |

## Pros

- Se trata igual a una pieza suelta y a un grupo.
- Se anidan paquetes dentro de paquetes.
- El cálculo es recursivo y sin `if`.

## Contras

- La interfaz común puede quedar muy general.
- Cuesta restringir qué puede ir adentro de qué.

## Cambio en vivo

Agregar `class ClaseOnline implements Servicio` y meterla dentro de un paquete.

## Cómo correrlo

```sh
cd p05_composite/malo  && java CompositeM.java
cd p05_composite/bueno && java CompositeB.java
```
