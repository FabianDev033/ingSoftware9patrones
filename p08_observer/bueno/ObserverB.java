package p08_observer.bueno;

// BUENO: Observer + SOLID.
// El botón solo avisa; los interesados se suscriben y reaccionan.
import java.util.ArrayList;
import java.util.List;

public class ObserverB {
    public static void main(String[] args) {
        Boton boton = new Boton();
        boton.suscribir(new GuardarObservador());
        boton.suscribir(new SonidoObservador());
        boton.click();
    }
}

// Observador: interfaz mínima (ISP, DIP).
interface Observador {
    void actualizar();
}

// Sujeto: guarda la lista y notifica, sin saber quién es cada uno.
class Boton {
    private final List<Observador> observadores = new ArrayList<>();

    void suscribir(Observador o)    { observadores.add(o); }
    void desuscribir(Observador o)  { observadores.remove(o); }

    private void notificar() {
        for (Observador o : observadores) o.actualizar();
    }

    void click() {
        System.out.println("Botón presionado");
        notificar();
    }
}

// Observadores concretos (SRP: cada uno hace una sola cosa).
class GuardarObservador implements Observador {
    public void actualizar() { System.out.println("Guardando..."); }
}

class SonidoObservador implements Observador {
    public void actualizar() { System.out.println("Sonido de click"); }
}

// OCP: "registrar en log" = class LogObservador implements Observador + suscribir. Boton no cambia.
