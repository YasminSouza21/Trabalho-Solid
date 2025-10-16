import model.*;
import service.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        CadastroLivroService cadastroLivro = new CadastroLivroService();
        ProcessarCompraService processarCompra = new ProcessarCompraService();

        Livro l1 = new Livro("Clean Code", 120.0, 1, "Boas práticas de programação");
        Livro l2 = new Livro("Java Efetivo", 150.0, 2, "Dicas avançadas para Java");
        cadastroLivro.cadastrarLivro(l1);
        cadastroLivro.cadastrarLivro(l2);

        Cliente cliente = new Cliente("yasmin@gmail.com", "Yasmin Souza", "123.456.789-00");

        processarCompra.realizarCompra(cliente, List.of(l1, l2));
    }
}
