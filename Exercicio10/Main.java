package Celular;

public class Main {

    public static void main(String[] args) {

        Celular celular = new Celular();

        celular.cadastrar("Samsung Galaxy S25");

        celular.mostrarBateria();

        celular.carregar();
        celular.mostrarBateria();

        celular.usar(30);
        celular.mostrarBateria();

        celular.usar(50);
        celular.mostrarBateria();

    }

}