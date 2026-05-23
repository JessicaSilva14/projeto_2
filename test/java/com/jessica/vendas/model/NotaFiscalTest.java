package com.jessica.vendas.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NotaFiscalTest {

    private Cliente cliente;
    private NotaFiscal notaFiscal;

    @BeforeEach
    public void setUp() {
        // Inicializa o cenário básico antes de cada teste
        cliente = new Cliente("Jessica Silva", "123.456.789-00");
        notaFiscal = new NotaFiscal(2026, cliente);
    }

    @Test
    public void deveCalcularValorTotalComVariosProdutos() {
        // Cenário
        Produto notebook = new Produto("Notebook", 3500.00);
        Produto mouse = new Produto("Mouse Wireless", 120.00);

        // Ação
        notaFiscal.adicionarProduto(notebook);
        notaFiscal.adicionarProduto(mouse);

        // Verificação
        assertEquals(3620.00, notaFiscal.calcularValorTotal(), 0.001);
    }

    @Test
    public void deveRetornarZeroQuandoNaoHouverProdutos() {
        // Verificação direta em uma nota vazia
        assertEquals(0.0, notaFiscal.calcularValorTotal(), 0.001);
    }

    @Test
    public void deveLancarExcecaoAoAdicionarProdutoComPrecoNegativo() {
        // Verifica se a validação que criamos na classe Produto está funcionando
        assertThrows(IllegalArgumentException.class, () -> {
            new Produto("Teclado Quebrado", -50.00);
        });
    }
}