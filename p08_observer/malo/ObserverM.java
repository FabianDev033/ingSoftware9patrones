package p08_observer.malo;

// MALO: sin patrón y sin SOLID.
// El botón conoce y llama a mano a todo lo que tiene que pasar cuando se hace click.
public class ObserverM {
    public static void main(String[] args) {
        new Boton().click();
    }
}

class Boton {
    // Rompe DIP: depende de las clases concretas.
    // Rompe OCP: para sumar "enviar email" hay que modificar click().
    // Rompe SRP: el botón decide todo lo que pasa después.
    private final Guardado guardado = new Guardado();
    private final Sonido sonido = new Sonido();

    void click() {
        System.out.println("Botón presionado");
        guardado.guardar();
        sonido.reproducir();
    }
}

class Guardado {
    void guardar() { System.out.println("Guardando..."); }
}

class Sonido {
    void reproducir() { System.out.println("Sonido de click"); }
}
