# Observer (Comportamiento)

**Problema:** Cuando algo pasa (un click), el objeto llama a mano a cada clase interesada. Sumar una reacción obliga a modificarlo.

**Idea:** El sujeto guarda una lista de observadores y, cuando cambia, avisa a todos. Cada interesado se suscribe solo.

## UML (versión buena)

```mermaid
classDiagram
    class Boton {
        -List~Observador~ observadores
        +suscribir(Observador) void
        +desuscribir(Observador) void
        -notificar() void
        +click() void
    }
    class Observador {
        <<interface>>
        +actualizar() void
    }
    class GuardarObservador {
        +actualizar() void
    }
    class SonidoObservador {
        +actualizar() void
    }
    Boton o-- Observador : notifica 0..*
    Observador <|.. GuardarObservador
    Observador <|.. SonidoObservador
```

## Lado malo vs. lado bueno

| Principio | `malo/` (sin patrón, sin SOLID) | `bueno/` (con patrón y SOLID) |
|---|---|---|
| SRP | El botón decide todo lo que pasa después | El botón solo avisa |
| OCP | Una reacción nueva modifica `click()` | Una reacción nueva = un observador nuevo |
| ISP | — | `Observador` tiene un solo método |
| DIP | Depende de `Guardado` y `Sonido` | Depende de `Observador` |

## Pros

- Bajo acoplamiento entre quien avisa y quien reacciona.
- Se suscriben y desuscriben en ejecución.

## Contras

- No se garantiza el orden de aviso.
- Si no se desuscriben, quedan referencias colgadas (memory leaks).

## Cambio en vivo

Agregar `class LogObservador implements Observador` y `boton.suscribir(new LogObservador())`.

## Cómo correrlo

```sh
cd p08_observer/malo  && java ObserverM.java
cd p08_observer/bueno && java ObserverB.java
```
