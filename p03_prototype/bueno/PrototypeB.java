package p03_prototype.bueno;

// BUENO: Prototype + SOLID.
// El objeto sabe clonarse a sí mismo; el cliente solo pide una copia.
public class PrototypeB {
    public static void main(String[] args) {
        Circulo base = new Circulo(15, "Rojo", 3);

        Circulo copia = (Circulo) base.clonar();
        copia.setColor("Verde");      // modificar la copia no toca el original

        base.dibujar();
        copia.dibujar();
    }
}

// Prototipo: contrato para cualquier forma que se pueda clonar (DIP).
interface Forma {
    Forma clonar();
    void dibujar();
}

class Circulo implements Forma {
    private int radio;
    private String color;
    private int borde;

    Circulo(int radio, String color, int borde) {
        this.radio = radio;
        this.color = color;
        this.borde = borde;
    }

    // SRP: copiar un Circulo es responsabilidad del propio Circulo.
    public Forma clonar() {
        return new Circulo(radio, color, borde);
    }

    void setColor(String color) { this.color = color; }

    public void dibujar() {
        System.out.println("Círculo radio " + radio + ", color " + color + ", borde " + borde);
    }
}

// OCP: una forma nueva (Cuadrado implements Forma) se clona igual, sin tocar el cliente.
// Ojo: si hubiera listas u objetos adentro, hay que copiarlos también (copia profunda).
