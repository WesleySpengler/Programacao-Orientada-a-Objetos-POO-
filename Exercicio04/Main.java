package Funcionario;

public class Main {

    public static void main(String[] args) {

        Funcionario funcionario = new Funcionario();

        funcionario.cadastrar("Wesley", 3000);

        funcionario.aumentarSalario(15);

        funcionario.exibirDados();

    }

}