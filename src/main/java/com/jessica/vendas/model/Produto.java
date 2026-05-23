package com.jessica.vendas.model;

public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("O preço do produto não pode ser negativo.");
        }
        this.nome = nome;
        this.preco = preco;
    }

    // Getters
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
}