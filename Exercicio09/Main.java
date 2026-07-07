package ArCondicionado;

public class Main {

    public static void main(String[] args) {

        ArCondicionado ar = new ArCondicionado();

        ar.ligar();

        ar.exibirTemperatura();

        ar.aumentarTemperatura();
        ar.exibirTemperatura();

        ar.diminuirTemperatura();
        ar.exibirTemperatura();

        ar.diminuirTemperatura();
        ar.exibirTemperatura();

    }

}