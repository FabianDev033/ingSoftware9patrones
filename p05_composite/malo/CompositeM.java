package p05_composite.malo;

// MALO: sin patrón y sin SOLID.
// El paquete solo acepta clases sueltas: no se puede meter un paquete dentro de otro,
// y quien calcula precios tiene que preguntar qué tipo es cada cosa.
import java.util.ArrayList;
import java.util.List;

public class CompositeM {
    public static void main(String[] args) {
        Paquete combo = new Paquete("Combo Fitness");
        combo.agregar(new Clase("Musculación", 15000));
        combo.agregar(new Clase("Zumba", 8000));

        Clase crossfit = new Clase("Crossfit", 12000);

        // Rompe OCP y LSP: Clase y Paquete no se pueden usar igual; hay que distinguirlos.
        List<Object> carrito = new ArrayList<>();
        carrito.add(combo);
        carrito.add(crossfit);

        double total = 0;
        for (Object o : carrito) {
            if (o instanceof Clase) total += ((Clase) o).precio;
            else if (o instanceof Paquete) total += ((Paquete) o).precioTotal();
        }
        System.out.println("Total: $" + total);
    }
}

class Clase {
    String nombre;
    double precio;
    Clase(String nombre, double precio) { this.nombre = nombre; this.precio = precio; }
}

class Paquete {
    String nombre;
    List<Clase> clases = new ArrayList<>();   // solo Clase: un Paquete no puede tener otro Paquete
    Paquete(String nombre) { this.nombre = nombre; }
    void agregar(Clase c) { clases.add(c); }
    double precioTotal() {
        double t = 0;
        for (Clase c : clases) t += c.precio;
        return t * 0.9;
    }
}
