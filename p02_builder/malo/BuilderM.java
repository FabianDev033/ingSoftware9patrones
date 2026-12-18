package p02_builder.malo;

// MALO: sin patrón y sin SOLID.
// Constructor "telescópico": muchos parámetros, varios opcionales, en un orden que hay que adivinar.
public class BuilderM {
    public static void main(String[] args) {
        // ¿Qué es cada null? ¿Qué es el true? Se lee mal y es fácil equivocarse.
        Pedido p1 = new Pedido("Hamburguesa", "Coca", null, true);
        Pedido p2 = new Pedido("Milanesa", null, "Flan", false);
        p1.mostrar();
        p2.mostrar();
    }
}

class Pedido {
    String plato;
    String bebida;
    String postre;
    boolean papasGrandes;

    // Rompe OCP: cada opción nueva cambia este constructor y TODAS las llamadas.
    // Rompe SRP: el mismo objeto se arma y se representa, todo en un constructor gigante.
    Pedido(String plato, String bebida, String postre, boolean papasGrandes) {
        this.plato = plato;
        this.bebida = bebida;
        this.postre = postre;
        this.papasGrandes = papasGrandes;
    }

    void mostrar() {
        System.out.println(plato + " | " + bebida + " | " + postre + " | papas grandes: " + papasGrandes);
    }
}
