package Celular;

public class Celular {

    private String modelo;
    private int bateria;

    public void cadastrar(String modelo) {
        this.modelo = modelo;
        this.bateria = 50;
    }

    public void carregar() {

        bateria += 20;

        if (bateria > 100) {
            bateria = 100;
        }

        System.out.println("Celular carregado.");

    }

    public void usar(int percentual) {

        if (percentual <= bateria) {
            bateria -= percentual;
            System.out.println("Celular utilizado.");
        } else {
            bateria = 0;
            System.out.println("A bateria acabou.");
        }

    }

    public void mostrarBateria() {

        System.out.println("=============================");
        System.out.println("Modelo: " + modelo);
        System.out.println("Bateria: " + bateria + "%");
        System.out.println("=============================\n");

    }

}