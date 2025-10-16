package model;

import java.time.LocalDateTime;
import java.util.List;

public class Compra {
    private Cliente cliente;
    private List<Livro> livros;
    private LocalDateTime dataCompra;
    private double valorTotal;

    public Compra(Cliente cliente, List<Livro> livros) {
        this.cliente = cliente;
        this.livros = livros;
        this.dataCompra = LocalDateTime.now();
        this.valorTotal = calcularTotal();
    }

    private double calcularTotal() {
        return livros.stream().mapToDouble(Livro::getPreco).sum();
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public LocalDateTime getDataCompra() {
        return dataCompra;
    }
}
