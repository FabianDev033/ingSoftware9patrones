# State (Comportamiento)

**Problema:** El estado es un `String` y cada acción es un `if/else` sobre él. Un estado nuevo obliga a tocar todos los métodos.

**Idea:** Cada estado es una clase con su propio comportamiento; el contexto guarda el estado actual y le delega las acciones.

## UML (versión buena)

```mermaid
classDiagram
    class Pedido {
        -Estado estado
        +setEstado(Estado) void
        +avanzar() void
        +cancelar() void
    }
    class Estado {
        <<interface>>
        +avanzar(Pedido) void
        +cancelar(Pedido) void
    }
    class Recibido
    class EnPreparacion
    class Entregado
    class Cancelado
    Pedido --> Estado : delega
    Estado <|.. Recibido
    Estado <|.. EnPreparacion
    Estado <|.. Entregado
    Estado <|.. Cancelado
```

## Lado malo vs. lado bueno

| Principio | `malo/` (sin patrón, sin SOLID) | `bueno/` (con patrón y SOLID) |
|---|---|---|
| SRP | Las reglas de todos los estados en una clase | Una clase por estado |
| OCP | Un estado nuevo toca `avanzar()` y `cancelar()` | Un estado nuevo es una clase nueva |
| DIP | — | `Pedido` depende de `Estado` |

## Pros

- Las reglas de cada estado quedan juntas en su clase.
- El contexto no tiene `if`.

## Contras

- Es demasiado para dos o tres estados.
- Los estados conocen al estado siguiente (se acoplan entre sí).

## Cambio en vivo

Agregar `class Listo implements Estado` entre `EnPreparacion` y `Entregado`.

## Cómo correrlo

```sh
cd p09_state/malo  && java StateM.java
cd p09_state/bueno && java StateB.java
```
