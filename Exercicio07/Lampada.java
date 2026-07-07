package Lampada;

public class Lampada {

    private boolean ligada;

    public void ligar() {

        if (!ligada) {
            ligada = true;
            System.out.println("A lâmpada foi ligada.");
        } else {
            System.out.println("A lâmpada já está ligada.");
        }

    }

    public void desligar() {

        if (ligada) {
            ligada = false;
            System.out.println("A lâmpada foi desligada.");
        } else {
            System.out.println("A lâmpada já está desligada.");
        }

    }

    public void mostrarEstado() {

        System.out.println("========================");

        if (ligada) {
            System.out.println("Estado: Ligada");
        } else {
            System.out.println("Estado: Desligada");
        }

        System.out.println("========================\n");

    }

}