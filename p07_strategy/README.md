# Strategy (Comportamiento)

**Problema:** Un método con un `if/else` gigante para elegir entre varios algoritmos (medios de pago).

**Idea:** Cada algoritmo es una clase que implementa la misma interfaz; el contexto recibe una y la puede cambiar en ejecución.

## UML (versión buena)

```mermaid
classDiagram
    class Carrito {
        -EstrategiaPago estrategia
        +setEstrategia(EstrategiaPago) void
        +pagar(int) void
    }
    class EstrategiaPago {
        <<interface>>
        +pagar(int) void
    }
    class PagoTarjeta {
        +pagar(int) void
    }
    class PagoPayPal {
        +pagar(int) void
    }
    Carrito --> EstrategiaPago : usa
    EstrategiaPago <|.. PagoTarjeta
    EstrategiaPago <|.. PagoPayPal
```

## Lado malo vs. lado bueno

| Principio | `malo/` (sin patrón, sin SOLID) | `bueno/` (con patrón y SOLID) |
|---|---|---|
| SRP | El carrito sabe cómo funciona cada pago | Cada pago en su clase |
| OCP | Un medio nuevo = otro `else if` | Un medio nuevo = una clase nueva |
| LSP | — | Cualquier estrategia reemplaza a otra |
| DIP | — | El carrito depende de `EstrategiaPago` |

## Pros

- Se cambia el algoritmo en ejecución.
- Cada variante está aislada en su clase.
- Se elimina el `if/else`.

## Contras

- El cliente tiene que saber qué estrategia elegir.
- Más clases para algoritmos simples.

## Cambio en vivo

Agregar `class PagoMercadoPago implements EstrategiaPago` y usarla con `setEstrategia`.

## Cómo correrlo

```sh
cd p07_strategy/malo  && java StrategyM.java
cd p07_strategy/bueno && java StrategyB.java
```
