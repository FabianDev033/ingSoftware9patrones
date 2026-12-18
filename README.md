# IngSoft · 9 patrones de diseño

Nueve patrones GoF, tres por tipo, en Java y lo más simples posible. Cada patrón tiene dos versiones del mismo problema:

- `malo/`: sin patrón y rompiendo SOLID (if/else, `new` por todos lados, clases que hacen de todo).
- `bueno/`: con el patrón aplicado y respetando SOLID.

Cada carpeta tiene un `README.md` con el UML, la comparación malo vs. bueno, pros, contras y un cambio para hacer en vivo. Los comentarios del código marcan qué principio se rompe o se cumple.

| # | Patrón | Tipo | Ejemplo |
|---|---|---|---|
| 1 | [Factory Method](01-factory-method) | Creacional | Notificaciones Email / SMS |
| 2 | [Builder](02-builder) | Creacional | Pedido de comida con opcionales |
| 3 | [Prototype](03-prototype) | Creacional | Clonar un círculo |
| 4 | [Adapter](04-adapter) | Estructural | Impresora vieja → interfaz nueva |
| 5 | [Composite](05-composite) | Estructural | Clases y paquetes de gimnasio |
| 6 | [Decorator](06-decorator) | Estructural | Jugador con fuego / veneno |
| 7 | [Strategy](07-strategy) | Comportamiento | Medios de pago del carrito |
| 8 | [Observer](08-observer) | Comportamiento | Botón que avisa a suscriptores |
| 9 | [State](09-state) | Comportamiento | Estados de un pedido |

## Qué principio SOLID aparece en cada uno

| Patrón | SRP | OCP | LSP | ISP | DIP |
|---|:-:|:-:|:-:|:-:|:-:|
| Factory Method | ✓ | ✓ |  |  | ✓ |
| Builder | ✓ | ✓ |  |  |  |
| Prototype | ✓ | ✓ |  |  |  |
| Adapter | ✓ | ✓ |  |  | ✓ |
| Composite |  | ✓ | ✓ |  | ✓ |
| Decorator | ✓ | ✓ |  |  | ✓ |
| Strategy | ✓ | ✓ | ✓ |  | ✓ |
| Observer | ✓ | ✓ |  | ✓ | ✓ |
| State | ✓ | ✓ |  |  | ✓ |

OCP aparece en los nueve: la idea común es que lo nuevo se agrega con una clase nueva, sin modificar lo que ya funciona.

## Cómo correr un ejemplo

Con Java 11 o más nuevo, cada archivo se ejecuta sin compilar aparte. Cada patrón tiene dos: `<Patrón>M.java` (versión mala) y `<Patrón>B.java` (versión buena):

```sh
cd 07-strategy/bueno
java StrategyB.java
```

Si en la consola de Windows salen mal los acentos: `java -Dstdout.encoding=UTF-8 StrategyB.java`.
