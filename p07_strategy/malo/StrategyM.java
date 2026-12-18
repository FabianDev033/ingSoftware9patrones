package p07_strategy.malo;

// MALO: sin patrón y sin SOLID.
// Todos los medios de pago viven en un if/else dentro del carrito.
public class StrategyM {
    public static void main(String[] args) {
        Carrito carrito = new Carrito();
        carrito.pagar("TARJETA", 1000);
        carrito.pagar("PAYPAL", 500);
    }
}

class Carrito {
    // Rompe OCP: Mercado Pago = otro else if acá.
    // Rompe SRP: el carrito sabe cómo funciona cada medio de pago.
    void pagar(String medio, int monto) {
        if (medio.equals("TARJETA")) {
            System.out.println("Pagado $" + monto + " con tarjeta");
        } else if (medio.equals("PAYPAL")) {
            System.out.println("Pagado $" + monto + " con PayPal");
        } else {
            System.out.println("Medio de pago desconocido");
        }
    }
}
