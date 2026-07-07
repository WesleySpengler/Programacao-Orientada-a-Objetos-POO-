package Biblioteca;

public class Main {

    public static void main(String[] args) {

        Livro livro1 = new Livro();
        Livro livro2 = new Livro();
        Usuario usuario = new Usuario();

        livro1.cadastrar("Dom Casmurro", "Machado de Assis", 3);
        livro2.cadastrar("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 2);

        usuario.cadastrar("Wesley", "2026001");

        System.out.println("DADOS DO USUÁRIO");
        usuario.exibirUsuario();

        System.out.println("LIVROS CADASTRADOS");
        livro1.exibirLivro();
        livro2.exibirLivro();

        System.out.println("EMPRÉSTIMOS");
        livro1.emprestarLivro();
        livro2.emprestarLivro();

        System.out.println();

        System.out.println("ESTOQUE APÓS EMPRÉSTIMOS");
        livro1.exibirLivro();
        livro2.exibirLivro();

        System.out.println("DEVOLUÇÃO");
        livro1.devolverLivro();

        System.out.println();

        System.out.println("ESTOQUE FINAL");
        livro1.exibirLivro();
        livro2.exibirLivro();

    }

}