class Veiculo {
    void ligar() {
        System.out.println("O veículo está ligado.");
    }
}

class Carro extends Veiculo {
    void abrirPorta() {
        System.out.println("A porta do carro foi aberta.");
    }
}

public class Heranca {
    public static void main(String[] args) {
        Carro carro = new Carro();
        carro.ligar();
        carro.abrirPorta();
    }
}