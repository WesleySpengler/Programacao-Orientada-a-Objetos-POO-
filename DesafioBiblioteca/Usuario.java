package Biblioteca;

public class Usuario {

    private String nome;
    private String matricula;

    public void cadastrar(String nome, String matricula) {

        this.nome = nome;
        this.matricula = matricula;

    }

    public void exibirUsuario() {

        System.out.println("==============================");
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("==============================\n");

    }

}