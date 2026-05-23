package com.jessica.vendas.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NotaFiscal {
    private int numero;
    private Cliente cliente;
    private List<Produto> produtos;

    public NotaFiscal(int numero, Cliente cliente) {
        this.numero = numero;
        this.cliente = cliente;
        this.produtos = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("Não é possível adicionar um produto nulo.");
        }
        this.produtos.add(produto);
    }

    public double calcularValorTotal() {
        // Soma o preço de todos os produtos presentes na lista
        return produtos.stream()
                .mapToDouble(Produto::getPreco)
                .sum();
    }

    // Getters
    public int getNumero() { return numero; }
    public Cliente getCliente() { return cliente; }
    
    // Retorna uma lista imutável para proteger o encapsulamento
    public List<Produto> getProdutos() { 
        return Collections.unmodifiableList(produtos); 
    }
}