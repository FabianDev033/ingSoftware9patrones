package p07_strategy.bueno;

// BUENO: Strategy + SOLID.
// Cada medio de pago es una estrategia; el carrito la recibe y la puede cambiar en ejecución.
public class StrategyB {
    public static void main(String[] args) {
        Carrito carrito = new Carrito();

        carrito.setEstrategia(new PagoTarjeta());
        carrito.pagar(1000);

        carrito.setEstrategia(new PagoPayPal());   // cambio de algoritmo en tiempo de ejecución
        carrito.pagar(500);
    }
}

// Estrategia (DIP: el carrito depende de esto, no de un pago concreto).
interface EstrategiaPago {
    void pagar(int monto);
}

// Estrategias concretas (SRP: una clase por medio; LSP: cualquiera reemplaza a otra).
class PagoTarjeta implements EstrategiaPago {
    public void pagar(int monto) { System.out.println("Pagado $" + monto + " con tarjeta"); }
}

class PagoPayPal implements EstrategiaPago {
    public void pagar(int monto) { System.out.println("Pagado $" + monto + " con PayPal"); }
}

// Contexto.
class Carrito {
    private EstrategiaPago estrategia;

    void setEstrategia(EstrategiaPago e) { this.estrategia = e; }

    void pagar(int monto) { estrategia.pagar(monto); }
}

// OCP: Mercado Pago = class PagoMercadoPago implements EstrategiaPago. Carrito no cambia.
