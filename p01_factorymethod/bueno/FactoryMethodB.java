package p01_factorymethod.bueno;

// BUENO: Factory Method + SOLID.
// Cada creador concreto decide qué notificación crear; el código que la usa no hace new.
public class FactoryMethodB {
    public static void main(String[] args) {
        Creador[] creadores = { new CreadorEmail(), new CreadorSms() };
        for (Creador c : creadores) {
            c.avisar("Tu turno es mañana");
        }
    }
}

// Producto: la interfaz común (DIP: todos dependen de esto).
interface Notificacion {
    void enviar(String mensaje);
}

class Email implements Notificacion {
    public void enviar(String m) { System.out.println("Email: " + m); }
}

class Sms implements Notificacion {
    public void enviar(String m) { System.out.println("SMS: " + m); }
}

// Creador: define el factory method y lo usa sin saber qué clase concreta sale.
abstract class Creador {
    protected abstract Notificacion crear();   // <- el factory method

    public void avisar(String mensaje) {
        Notificacion n = crear();
        n.enviar(mensaje);
    }
}

// Creadores concretos: cada uno decide qué crear (SRP: solo crean).
class CreadorEmail extends Creador {
    protected Notificacion crear() { return new Email(); }
}

class CreadorSms extends Creador {
    protected Notificacion crear() { return new Sms(); }
}

// OCP: para WhatsApp se agregan WhatsApp + CreadorWhatsApp sin tocar nada de lo anterior.
