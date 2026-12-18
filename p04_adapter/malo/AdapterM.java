package p04_adapter.malo;

// MALO: sin patrón y sin SOLID.
// El cliente conoce las dos impresoras y pregunta cuál es para llamar al método correcto.
public class AdapterM {
    public static void main(String[] args) {
        Cliente cliente = new Cliente();
        cliente.imprimir(new ImpresoraNueva(), "Factura 001");
        cliente.imprimir(new ImpresoraVieja(), "Factura 002");
    }
}

class Cliente {
    // Rompe DIP: depende de las dos clases concretas.
    // Rompe OCP: una tercera impresora es otro instanceof acá.
    void imprimir(Object impresora, String texto) {
        if (impresora instanceof ImpresoraNueva) {
            ((ImpresoraNueva) impresora).imprimir(texto);
        } else if (impresora instanceof ImpresoraVieja) {
            ((ImpresoraVieja) impresora).imprimirDocumento(texto);
        }
    }
}

class ImpresoraNueva {
    void imprimir(String t) { System.out.println("Impresora nueva: " + t); }
}

// Código viejo o de terceros: no lo podemos modificar.
class ImpresoraVieja {
    void imprimirDocumento(String d) { System.out.println("Impresora vieja: " + d); }
}
