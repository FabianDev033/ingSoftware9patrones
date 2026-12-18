# Adapter (Estructural)

**Problema:** Tenemos una clase vieja o de terceros con una interfaz distinta a la que espera nuestro código, y no la podemos modificar.

**Idea:** Una clase adaptadora implementa la interfaz que espera el cliente y, por dentro, llama a la clase vieja.

## UML (versión buena)

```mermaid
classDiagram
    class Impresora {
        <<interface>>
        +imprimir(String) void
    }
    class ImpresoraNueva {
        +imprimir(String) void
    }
    class ImpresoraAdapter {
        -ImpresoraVieja vieja
        +imprimir(String) void
    }
    class ImpresoraVieja {
        +imprimirDocumento(String) void
    }
    class Cliente {
        +imprimir(Impresora, String) void
    }
    Impresora <|.. ImpresoraNueva
    Impresora <|.. ImpresoraAdapter
    ImpresoraAdapter --> ImpresoraVieja : adapta
    Cliente ..> Impresora : usa
```

## Lado malo vs. lado bueno

| Principio | `malo/` (sin patrón, sin SOLID) | `bueno/` (con patrón y SOLID) |
|---|---|---|
| SRP | El cliente traduce y además imprime | El Adapter solo traduce |
| OCP | Otra impresora = otro `instanceof` | Otra impresora = otro Adapter |
| DIP | Depende de las dos clases concretas | Depende de `Impresora` |

## Pros

- Reutiliza código viejo sin tocarlo.
- El cliente no se entera de que hay una clase vieja.

## Contras

- Suma clases de traducción.
- Si hay muchas incompatibilidades, se acumulan adaptadores.

## Cambio en vivo

Una impresora láser con `printLaser(String)`: crear `LaserAdapter implements Impresora`.

## Cómo correrlo

```sh
cd p04_adapter/malo  && java AdapterM.java
cd p04_adapter/bueno && java AdapterB.java
```
