package p04_adapter.bueno;

// BUENO: Adapter + SOLID.
// El adaptador traduce la interfaz vieja a la que espera el cliente.
public class AdapterB {
    public static void main(String[] args) {
        Cliente cliente = new Cliente();
        cliente.imprimir(new ImpresoraNueva(), "Factura 001");
        cliente.imprimir(new ImpresoraAdapter(new ImpresoraVieja()), "Factura 002");
    }
}

// Target: la interfaz que espera el cliente.
interface Impresora {
    void imprimir(String texto);
}

// DIP: el cliente solo conoce la interfaz Impresora.
class Cliente {
    void imprimir(Impresora impresora, String texto) {
        impresora.imprimir(texto);
    }
}

class ImpresoraNueva implements Impresora {
    public void imprimir(String t) { System.out.println("Impresora nueva: " + t); }
}

// Adaptee: código viejo que no tocamos.
class ImpresoraVieja {
    void imprimirDocumento(String d) { System.out.println("Impresora vieja: " + d); }
}

// Adapter: implementa la interfaz nueva y por dentro usa la vieja.
// SRP: su única tarea es traducir.
class ImpresoraAdapter implements Impresora {
    private final ImpresoraVieja vieja;

    ImpresoraAdapter(ImpresoraVieja vieja) { this.vieja = vieja; }

    public void imprimir(String texto) {
        vieja.imprimirDocumento(texto);
    }
}

// OCP: otra impresora incompatible = otro Adapter. Cliente no cambia.
