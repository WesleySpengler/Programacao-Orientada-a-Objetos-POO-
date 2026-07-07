package ExercicioPOO1;


public class Main {

    public static void main(String[] args) {

        Produto produto = new Produto();

        produto.cadastrar("Notebook", 3500.00, 10);

        produto.aumentarEstoque(20);

        produto.diminuirEstoque(5);

        produto.exibirDados();

    }

}