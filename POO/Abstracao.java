abstract class Forma {
    abstract void desenhar();
}

class Circulo extends Forma {
    void desenhar() {
        System.out.println("Desenhando um círculo");
    }
}

public class Abstracao {
    public static void main(String[] args) {
        Forma forma = new Circulo();
        forma.desenhar();
    }
}