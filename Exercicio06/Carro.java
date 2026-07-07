package Carro;


public class Carro {

    private String modelo;
    private String marca;
    private int velocidadeAtual;

    public void cadastrar(String modelo, String marca) {
        this.modelo = modelo;
        this.marca = marca;
        this.velocidadeAtual = 0;
    }

    public void acelerar(int velocidade) {
        velocidadeAtual += velocidade;
        System.out.println("O carro acelerou " + velocidade + " km/h.");
    }

    public void frear(int velocidade) {

        if (velocidade <= velocidadeAtual) {
            velocidadeAtual -= velocidade;
            System.out.println("O carro reduziu " + velocidade + " km/h.");
        } else {
            velocidadeAtual = 0;
            System.out.println("O carro parou.");
        }

    }

    public void exibirVelocidade() {

        System.out.println("=================================");
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Velocidade Atual: " + velocidadeAtual + " km/h");
        System.out.println("=================================\n");

    }

}