package p02_builder.bueno;

// BUENO: Builder + SOLID.
// El pedido se arma paso a paso; solo se llama a lo que se necesita.
public class BuilderB {
    public static void main(String[] args) {
        Pedido p1 = new Pedido.Builder("Hamburguesa")
                .bebida("Coca")
                .papasGrandes()
                .build();

        Pedido p2 = new Pedido.Builder("Milanesa")
                .postre("Flan")
                .build();

        p1.mostrar();
        p2.mostrar();
    }
}

// Producto: inmutable (final) y con constructor privado.
class Pedido {
    private final String plato;
    private final String bebida;
    private final String postre;
    private final boolean papasGrandes;

    private Pedido(Builder b) {
        this.plato = b.plato;
        this.bebida = b.bebida;
        this.postre = b.postre;
        this.papasGrandes = b.papasGrandes;
    }

    void mostrar() {
        System.out.println(plato + " | " + bebida + " | " + postre + " | papas grandes: " + papasGrandes);
    }

    // Builder: SRP, su única tarea es armar el Pedido.
    static class Builder {
        private final String plato;            // obligatorio
        private String bebida = "Agua";        // opcionales con valor por defecto
        private String postre = "Sin postre";
        private boolean papasGrandes = false;

        Builder(String plato) { this.plato = plato; }

        Builder bebida(String b)  { this.bebida = b; return this; }
        Builder postre(String p)  { this.postre = p; return this; }
        Builder papasGrandes()    { this.papasGrandes = true; return this; }

        Pedido build() { return new Pedido(this); }
    }
}

// OCP: una opción nueva (ej. aderezo) es un atributo + un método en el Builder;
// los pedidos que ya existen no cambian.
