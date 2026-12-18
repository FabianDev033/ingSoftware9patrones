# Builder (Creacional)

**Problema:** Un constructor con muchos parámetros opcionales (constructor telescópico): hay que pasar `null` y adivinar el orden.

**Idea:** Un objeto aparte (el Builder) arma el producto paso a paso con métodos encadenados y al final llama a `build()`.

## UML (versión buena)

```mermaid
classDiagram
    class Pedido {
        -String plato
        -String bebida
        -String postre
        -boolean papasGrandes
        -Pedido(Builder)
        +mostrar() void
    }
    class Builder {
        -String plato
        -String bebida
        -String postre
        -boolean papasGrandes
        +Builder(String)
        +bebida(String) Builder
        +postre(String) Builder
        +papasGrandes() Builder
        +build() Pedido
    }
    Builder ..> Pedido : crea
```

## Lado malo vs. lado bueno

| Principio | `malo/` (sin patrón, sin SOLID) | `bueno/` (con patrón y SOLID) |
|---|---|---|
| SRP | El constructor arma y representa todo junto | El Builder solo arma; el Pedido solo representa |
| OCP | Cada opción nueva cambia el constructor y todas las llamadas | Opción nueva = un método más; los pedidos existentes no cambian |

## Pros

- Se lee claro: cada paso tiene nombre.
- Valores por defecto para lo opcional.
- El producto queda inmutable (`final`).

## Contras

- Se repiten los atributos en el producto y en el builder.
- Es demasiado para objetos con 2 o 3 atributos.

## Cambio en vivo

Agregar aderezo: un atributo en `Pedido` y en `Builder`, y el método `aderezo(String)` en el Builder.

## Cómo correrlo

```sh
cd p02_builder/malo  && java BuilderM.java
cd p02_builder/bueno && java BuilderB.java
```
