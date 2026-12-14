package br.com.edipo.fundamentos.semana03;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class ProdutoTest {

    @Test
    void deveAdicionarEstoque() {
        // Given: um produto com estoque 10        
        Produto produto = new Produto("Qualquer", 150.0, 10);

        produto.adicionarEstoque(5);

        assertEquals(15, produto.estoque);
    }

    @Test
    void deveRemoverQuandoHaEstoqueSuficiente() {
        Produto produto = new Produto("Teste", 150.0, 10);

        boolean removeu = produto.removerEstoque(3);

        assertTrue(removeu);
        assertEquals(7, produto.estoque);
    }

    @Test
    void deveRemoverTodoOEstoqueNoValorLimite() {
        Produto produto = new Produto("Teste", 150.0, 10);

        boolean removeu = produto.removerEstoque(10);

        assertTrue(removeu);
        assertEquals(0, produto.estoque);
    }

    @Test
    void naoDeveRemoverMaisQueOEstoque() {
        Produto produto = new Produto("Teste", 150.0, 10);

        boolean removeu = produto.removerEstoque(11);

        assertFalse(removeu);
        assertEquals(10, produto.estoque);
    }

    @Test
    void deveCalcularValorEmEstoque() {
        Produto produto = new Produto("Teste", 50.0, 3);

        double valor = produto.valorEmEstoque();

        assertEquals(150, valor, 0.001);
    }

    @Test
    void produtosDevemSerIndependentes() {
        Produto produtoA = new Produto("Teste", 150.0, 10);
        Produto produtoB = new Produto("Teste", 150.0, 10);

        produtoA.adicionarEstoque(3);

        assertEquals(13, produtoA.estoque);
        assertEquals(10, produtoB.estoque);
    }

    @Test
    void construtorSemEstoqueDeveComecarComZero() {
        //Given / When
        Produto produto = new Produto("Teste", 150.0);        
        // Then
        assertEquals(0, produto.estoque);
        assertEquals("Teste", produto.nome);
        assertEquals(150.00, produto.preco, 0.001);
    }

    @Disabled("Bug conhecido: preço negativo aceito. Corrigir na SCRUM-26")
    @Test
    void naoDeveAceitarPrecoNegativo() {
        Produto produto = new Produto("Teste", -10.0, 10);

        assertFalse(produto.preco < 0);
    }

    @Test
    void construtorCompletoDevePreencherAtributos() {
        //Given / When
        Produto produto = new Produto("Meia", 160.0, 35);        
        // Then
        assertEquals(35, produto.estoque);
        assertEquals("Meia", produto.nome);
        assertEquals(160.0, produto.preco, 0.001);
    }
}
