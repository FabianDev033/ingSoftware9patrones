package p09_state.bueno;

// BUENO: State + SOLID.
// Cada estado es una clase con su comportamiento; el pedido delega y no tiene ningún if.
public class StateB {
    public static void main(String[] args) {
        Pedido p = new Pedido();
        p.avanzar();     // Recibido -> En preparación
        p.avanzar();     // En preparación -> Entregado
        p.cancelar();    // ya entregado: no se puede
    }
}

// Estado (DIP: el pedido depende de esto).
interface Estado {
    void avanzar(Pedido p);
    void cancelar(Pedido p);
}

// Contexto: guarda el estado actual y le delega todo.
class Pedido {
    private Estado estado = new Recibido();

    void setEstado(Estado nuevo) {
        this.estado = nuevo;
        System.out.println("Ahora está: " + nuevo.getClass().getSimpleName());
    }

    void avanzar()  { estado.avanzar(this); }
    void cancelar() { estado.cancelar(this); }
}

// Estados concretos (SRP: cada uno conoce solo sus reglas y a qué estado pasa).
class Recibido implements Estado {
    public void avanzar(Pedido p)  { p.setEstado(new EnPreparacion()); }
    public void cancelar(Pedido p) { p.setEstado(new Cancelado()); }
}

class EnPreparacion implements Estado {
    public void avanzar(Pedido p)  { p.setEstado(new Entregado()); }
    public void cancelar(Pedido p) { p.setEstado(new Cancelado()); }
}

class Entregado implements Estado {
    public void avanzar(Pedido p)  { System.out.println("Ya fue entregado"); }
    public void cancelar(Pedido p) { System.out.println("No se puede cancelar: ya fue entregado"); }
}

class Cancelado implements Estado {
    public void avanzar(Pedido p)  { System.out.println("Está cancelado, no avanza"); }
    public void cancelar(Pedido p) { System.out.println("Ya estaba cancelado"); }
}

// OCP: un estado nuevo (ej. Listo) es una clase nueva; Pedido no cambia.
