package ArCondicionado;

public class ArCondicionado {

    private int temperaturaAtual;

    public void ligar() {
        temperaturaAtual = 24;
    }

    public void aumentarTemperatura() {

        if (temperaturaAtual < 30) {
            temperaturaAtual++;
            System.out.println("Temperatura aumentada.");
        } else {
            System.out.println("Temperatura máxima atingida.");
        }

    }

    public void diminuirTemperatura() {

        if (temperaturaAtual > 16) {
            temperaturaAtual--;
            System.out.println("Temperatura diminuída.");
        } else {
            System.out.println("Temperatura mínima atingida.");
        }

    }

    public void exibirTemperatura() {

        System.out.println("==============================");
        System.out.println("Temperatura Atual: " + temperaturaAtual + "°C");
        System.out.println("==============================\n");

    }

}