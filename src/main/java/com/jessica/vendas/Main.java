package com.jessica.vendas;

import com.jessica.vendas.model.Cliente;
import com.jessica.vendas.model.NotaFiscal;
import com.jessica.vendas.model.Produto;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Inicializando o Sistema de Vendas --- \n");

        // 1. Instanciando o Cliente da venda
        Cliente cliente = new Cliente("Jessica Silva", "123.456.789-00");

        // 2. Criando a Nota Fiscal vinculada a esse cliente
        NotaFiscal nota = new NotaFiscal(1001, cliente);

        // 3. Cadastrando alguns produtos
        Produto p1 = new Produto("Notebook Dell Inspiron", 4200.00);
        Produto p2 = new Produto("Mouse Gamer Sem Fio", 180.50);
        Produto p3 = new Produto("Teclado Mecânico RGB", 350.00);

        // 4. Adicionando os produtos na Nota Fiscal
        nota.adicionarProduto(p1);
        nota.adicionarProduto(p2);
        nota.adicionarProduto(p3);

        // 5. Exibindo o resumo da venda no console
        System.out.println("Nota Fiscal Nº: " + nota.getNumero());
        System.out.println("Cliente: " + nota.getCliente().getNome() + " (CPF: " + nota.getCliente().getCpf() + ")");
        System.out.println("----------------------------------------");
        System.out.println("Itens Comprados:");
        
        for (Produto produto : nota.getProdutos()) {
            System.out.println(" - " + produto.getNome() + ": R$ " + String.format("%.2f", produto.getPreco()));
        }
        
        System.out.println("----------------------------------------");
        System.out.println("Valor Total da Venda: R$ " + String.format("%.2f", nota.calcularValorTotal()));
    }
}