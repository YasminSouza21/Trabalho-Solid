package service;

import model.Livro;
import java.util.ArrayList;
import java.util.List;

public class CadastroLivroService {
    private List<Livro> livros = new ArrayList<>();

    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
        System.out.println("Livro cadastrado: " + livro.getTitulo());
    }

    public List<Livro> listarLivros() {
        return livros;
    }
}
