# IngSoft · 9 patrones de diseño

Nueve patrones GoF, tres por tipo, en Java y lo más simples posible. Cada patrón tiene dos versiones del mismo problema:

- `malo/`: sin patrón y rompiendo SOLID (if/else, `new` por todos lados, clases que hacen de todo).
- `bueno/`: con el patrón aplicado y respetando SOLID.

Cada carpeta tiene un `README.md` con el UML, la comparación malo vs. bueno, pros, contras y un cambio para hacer en vivo. Los comentarios del código marcan qué principio se rompe o se cumple.

| # | Patrón | Tipo | Ejemplo |
|---|---|---|---|
| 1 | [Factory Method](p01_factorymethod) | Creacional | Notificaciones Email / SMS |
| 2 | [Builder](p02_builder) | Creacional | Pedido de comida con opcionales |
| 3 | [Prototype](p03_prototype) | Creacional | Clonar un círculo |
| 4 | [Adapter](p04_adapter) | Estructural | Impresora vieja → interfaz nueva |
| 5 | [Composite](p05_composite) | Estructural | Clases y paquetes de gimnasio |
| 6 | [Decorator](p06_decorator) | Estructural | Jugador con fuego / veneno |
| 7 | [Strategy](p07_strategy) | Comportamiento | Medios de pago del carrito |
| 8 | [Observer](p08_observer) | Comportamiento | Botón que avisa a suscriptores |
| 9 | [State](p09_state) | Comportamiento | Estados de un pedido |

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
cd p07_strategy/bueno
java StrategyB.java
```

Cada archivo tiene su `package` (por ejemplo `p07_strategy.bueno`), que coincide con su carpeta. Así se puede abrir el repo entero en IntelliJ o VS Code sin choques de clases repetidas entre patrones.

También se puede compilar y correr desde la raíz del repo:

```sh
javac -d out p07_strategy/bueno/*.java
java -cp out p07_strategy.bueno.StrategyB
```

Si en la consola de Windows salen mal los acentos: `java -Dstdout.encoding=UTF-8 StrategyB.java`.
