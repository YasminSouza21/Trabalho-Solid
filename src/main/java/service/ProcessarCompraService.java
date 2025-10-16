package service;

import model.Cliente;
import model.Compra;
import model.Livro;
import java.util.List;

public class ProcessarCompraService {

    public Compra realizarCompra(Cliente cliente, List<Livro> livros) {
        if (livros.isEmpty()) {
            throw new IllegalArgumentException("Não é possível realizar uma compra sem livros.");
        }

        Compra compra = new Compra(cliente, livros);
        System.out.println("Compra realizada com sucesso para " + cliente.getNome());
        System.out.println("Total da compra: R$ " + compra.getValorTotal());
        return compra;
    }
}
