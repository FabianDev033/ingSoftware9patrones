package p03_prototype.malo;

// MALO: sin patrón y sin SOLID.
// Para copiar un círculo, el cliente tiene que conocer y copiar cada atributo a mano.
public class PrototypeM {
    public static void main(String[] args) {
        Circulo base = new Circulo(15, "Rojo", 3);

        // Rompe SRP: el cliente se encarga de saber cómo copiar un Circulo.
        // Si Circulo suma un atributo, hay que buscar y arreglar todas estas copias (rompe OCP).
        Circulo copia = new Circulo(base.radio, base.color, base.borde);
        copia.color = "Verde";

        base.dibujar();
        copia.dibujar();
    }
}

class Circulo {
    int radio;
    String color;
    int borde;

    Circulo(int radio, String color, int borde) {
        this.radio = radio;
        this.color = color;
        this.borde = borde;
    }

    void dibujar() {
        System.out.println("Círculo radio " + radio + ", color " + color + ", borde " + borde);
    }
}
