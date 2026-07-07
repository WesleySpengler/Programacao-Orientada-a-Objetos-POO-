package Carro;

public class Main {

    public static void main(String[] args) {

        Carro carro = new Carro();

        carro.cadastrar("Gol", "Volkswagen");

        carro.exibirVelocidade();

        carro.acelerar(60);
        carro.exibirVelocidade();

        carro.frear(20);
        carro.exibirVelocidade();

        carro.frear(50);
        carro.exibirVelocidade();

    }

}