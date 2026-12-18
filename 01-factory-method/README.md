# Factory Method (Creacional)

**Problema:** El código que usa un objeto también lo crea con `new` dentro de un `if/else`. Cada tipo nuevo obliga a modificar código que ya funcionaba.

**Idea:** Una clase define un método para crear el objeto (`crear()`), y cada subclase decide qué clase concreta devuelve.

## UML (versión buena)

```mermaid
classDiagram
    class Notificacion {
        <<interface>>
        +enviar(String) void
    }
    class Email {
        +enviar(String) void
    }
    class Sms {
        +enviar(String) void
    }
    class Creador {
        <<abstract>>
        #crear() Notificacion
        +avisar(String) void
    }
    class CreadorEmail {
        #crear() Notificacion
    }
    class CreadorSms {
        #crear() Notificacion
    }
    Notificacion <|.. Email
    Notificacion <|.. Sms
    Creador <|-- CreadorEmail
    Creador <|-- CreadorSms
    Creador ..> Notificacion : usa
    CreadorEmail ..> Email : crea
    CreadorSms ..> Sms : crea
```

## Lado malo vs. lado bueno

| Principio | `malo/` (sin patrón, sin SOLID) | `bueno/` (con patrón y SOLID) |
|---|---|---|
| SRP | `ServicioAvisos` crea y usa | El creador solo crea; `avisar()` solo usa |
| OCP | Otro `else if` por cada tipo | Clase nueva `CreadorWhatsApp`, nada se modifica |
| DIP | Depende de `Email` y `Sms` | Depende de `Notificacion` |

## Pros

- Separa crear de usar.
- Sumar un tipo nuevo no toca el código existente.
- El cliente trabaja contra la interfaz.

## Contras

- Aparece una subclase creadora por cada producto.
- Para casos chicos puede ser más código del necesario.

## Cambio en vivo

Agregar WhatsApp: `class WhatsApp implements Notificacion` y `class CreadorWhatsApp extends Creador`.

## Cómo correrlo

```sh
cd 01-factory-method/malo  && java FactoryMethodM.java
cd 01-factory-method/bueno && java FactoryMethodB.java
```
