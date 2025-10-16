package model;

public class Livro {
    private String titulo;
    private double preco;
    private int codigo;
    private String sinopse;

    public Livro(String titulo, double preco, int codigo, String sinopse) {
        this.titulo = titulo;
        this.preco = preco;
        this.codigo = codigo;
        this.sinopse = sinopse;
    }

    public String getTitulo() {
        return titulo;
    }

    public double getPreco() {
        return preco;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getSinopse() {
        return sinopse;
    }
}
