package br.com.edipo.fundamentos.semana03;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class ProdutoTest {

    @Test
    void deveAdicionarEstoque() {
        // Given: um produto com estoque 10
        Produto produto = new Produto();
        produto.estoque = 10;

        produto.adicionarEstoque(5);

        assertEquals(15, produto.estoque);
    }

    @Test
    void deveRemoverQuandoHaEstoqueSuficiente() {
        Produto produto = new Produto();
        produto.estoque = 10;

        boolean removeu = produto.removerEstoque(3);

        assertTrue(removeu);
        assertEquals(7, produto.estoque);
    }

    @Test
    void deveRemoverTodoOEstoqueNoValorLimite() {
        Produto produto = new Produto();
        produto.estoque = 10;

        boolean removeu = produto.removerEstoque(10);

        assertTrue(removeu);
        assertEquals(0, produto.estoque);
    }

    @Test
    void naoDeveRemoverMaisQueOEstoque() {
        Produto produto = new Produto();
        produto.estoque = 10;

        boolean removeu = produto.removerEstoque(11);

        assertFalse(removeu);
        assertEquals(10, produto.estoque);
    }
}
