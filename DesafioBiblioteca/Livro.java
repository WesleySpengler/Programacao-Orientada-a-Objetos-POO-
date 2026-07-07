package Biblioteca;

public class Livro {

    private String titulo;
    private String autor;
    private int quantidadeDisponivel;

    public void cadastrar(String titulo, String autor, int quantidadeDisponivel) {
        this.titulo = titulo;
        this.autor = autor;
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public void emprestarLivro() {

        if (quantidadeDisponivel > 0) {
            quantidadeDisponivel--;
            System.out.println("Livro emprestado com sucesso!");
        } else {
            System.out.println("Não há livros disponíveis.");
        }

    }

    public void devolverLivro() {

        quantidadeDisponivel++;
        System.out.println("Livro devolvido com sucesso!");

    }

    public void exibirLivro() {

        System.out.println("==============================");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Quantidade disponível: " + quantidadeDisponivel);
        System.out.println("==============================\n");

    }

}