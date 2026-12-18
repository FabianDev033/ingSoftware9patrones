package p09_state.malo;

// MALO: sin patrón y sin SOLID.
// El estado es un String y cada acción es un if/else sobre él.
public class StateM {
    public static void main(String[] args) {
        Pedido p = new Pedido();
        p.avanzar();     // Recibido -> En preparación
        p.avanzar();     // En preparación -> Entregado
        p.cancelar();    // ya entregado: no se puede
    }
}

class Pedido {
    String estado = "RECIBIDO";

    // Rompe OCP: un estado nuevo (ej. LISTO) obliga a tocar avanzar() Y cancelar().
    // Rompe SRP: las reglas de TODOS los estados están mezcladas en una clase.
    void avanzar() {
        if (estado.equals("RECIBIDO")) {
            estado = "EN_PREPARACION";
        } else if (estado.equals("EN_PREPARACION")) {
            estado = "ENTREGADO";
        } else {
            System.out.println("No puede avanzar desde " + estado);
            return;
        }
        System.out.println("Ahora está: " + estado);
    }

    void cancelar() {
        if (estado.equals("RECIBIDO") || estado.equals("EN_PREPARACION")) {
            estado = "CANCELADO";
            System.out.println("Pedido cancelado");
        } else {
            System.out.println("No se puede cancelar: " + estado);
        }
    }
}
