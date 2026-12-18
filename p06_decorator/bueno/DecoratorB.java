package p06_decorator.bueno;

// BUENO: Decorator + SOLID.
// Cada poder envuelve al jugador y le suma algo; se apilan en tiempo de ejecución.
public class DecoratorB {
    public static void main(String[] args) {
        Jugador j = new JugadorBasico();
        System.out.println(j.atacar());

        j = new ConFuego(j);
        System.out.println(j.atacar());

        j = new ConVeneno(j);                     // fuego + veneno, sin clase combinada
        System.out.println(j.atacar());
    }
}

// Componente (DIP: todos dependen de esto).
interface Jugador {
    String atacar();
}

// Componente concreto.
class JugadorBasico implements Jugador {
    public String atacar() { return "Ataque básico"; }
}

// Decorador base: ES un Jugador y TIENE un Jugador adentro.
abstract class JugadorDecorator implements Jugador {
    protected final Jugador envuelto;
    JugadorDecorator(Jugador envuelto) { this.envuelto = envuelto; }
}

// Decoradores concretos: SRP, una clase por poder.
class ConFuego extends JugadorDecorator {
    ConFuego(Jugador j) { super(j); }
    public String atacar() { return envuelto.atacar() + " con fuego"; }
}

class ConVeneno extends JugadorDecorator {
    ConVeneno(Jugador j) { super(j); }
    public String atacar() { return envuelto.atacar() + " con veneno"; }
}

// OCP: hielo = una clase ConHielo. Se combina sola con las demás.
