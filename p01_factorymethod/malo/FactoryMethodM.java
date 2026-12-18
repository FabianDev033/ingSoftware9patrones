package p01_factorymethod.malo;

// MALO: sin patrón y sin SOLID.
// El que USA la notificación también decide y CREA la clase concreta con new + if.
public class FactoryMethodM {
    public static void main(String[] args) {
        ServicioAvisos servicio = new ServicioAvisos();
        servicio.avisar("EMAIL", "Tu turno es mañana");
        servicio.avisar("SMS", "Tu turno es mañana");
    }
}

class ServicioAvisos {
    // Rompe OCP: para sumar WhatsApp hay que abrir este método y agregar otro if.
    // Rompe SRP: crea los objetos Y además los usa.
    // Rompe DIP: depende de las clases concretas Email y Sms.
    void avisar(String tipo, String mensaje) {
        if (tipo.equals("EMAIL")) {
            Email email = new Email();
            email.enviarEmail(mensaje);
        } else if (tipo.equals("SMS")) {
            Sms sms = new Sms();
            sms.enviarSms(mensaje);
        }
    }
}

class Email {
    void enviarEmail(String m) { System.out.println("Email: " + m); }
}

class Sms {
    void enviarSms(String m) { System.out.println("SMS: " + m); }
}
