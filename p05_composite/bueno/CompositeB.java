package p05_composite.bueno;

// BUENO: Composite + SOLID.
// Una clase suelta (hoja) y un paquete (compuesto) se usan igual, y los paquetes se anidan.
import java.util.ArrayList;
import java.util.List;

public class CompositeB {
    public static void main(String[] args) {
        Paquete combo = new Paquete("Combo Fitness", 0.10);
        combo.agregar(new Clase("Musculación", 15000));
        combo.agregar(new Clase("Zumba", 8000));

        Paquete vip = new Paquete("Combo VIP", 0.20);
        vip.agregar(combo);                       // un paquete DENTRO de otro
        vip.agregar(new Clase("Crossfit", 12000));

        Servicio s = vip;                         // se trata igual que una clase suelta
        System.out.println("Total VIP: $" + s.getPrecio());
    }
}

// Componente: la interfaz común de hojas y compuestos (LSP, DIP).
interface Servicio {
    double getPrecio();
}

// Hoja
class Clase implements Servicio {
    private final String nombre;
    private final double precio;
    Clase(String nombre, double precio) { this.nombre = nombre; this.precio = precio; }
    public double getPrecio() { return precio; }
}

// Compuesto: guarda Servicios, o sea, clases O paquetes.
class Paquete implements Servicio {
    private final String nombre;
    private final double descuento;
    private final List<Servicio> hijos = new ArrayList<>();

    Paquete(String nombre, double descuento) { this.nombre = nombre; this.descuento = descuento; }

    void agregar(Servicio s) { hijos.add(s); }

    public double getPrecio() {
        double total = 0;
        for (Servicio s : hijos) total += s.getPrecio();   // recursivo
        return total * (1 - descuento);
    }
}

// OCP: un servicio nuevo (ej. ClaseOnline implements Servicio) entra en cualquier paquete sin tocar nada.
