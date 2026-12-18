package p06_decorator.malo;

// MALO: sin patrón y sin SOLID.
// Una subclase por cada combinación de poderes: explosión de clases.
public class DecoratorM {
    public static void main(String[] args) {
        System.out.println(new Jugador().atacar());
        System.out.println(new JugadorFuego().atacar());
        System.out.println(new JugadorFuegoVeneno().atacar());
    }
}

class Jugador {
    String atacar() { return "Ataque básico"; }
}

class JugadorFuego extends Jugador {
    String atacar() { return "Ataque básico con fuego"; }
}

class JugadorVeneno extends Jugador {
    String atacar() { return "Ataque básico con veneno"; }
}

// Rompe OCP: un poder nuevo (hielo) obliga a crear JugadorHielo, JugadorFuegoHielo,
// JugadorVenenoHielo, JugadorFuegoVenenoHielo...
// Rompe SRP: la lógica de cada poder está repetida en varias clases.
class JugadorFuegoVeneno extends Jugador {
    String atacar() { return "Ataque básico con fuego con veneno"; }
}
