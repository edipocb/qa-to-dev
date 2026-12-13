package br.com.edipo.fundamentos.semana03;

public class Loja {

    public static void main(String[] args) {

        Produto tenis = new Produto("Mega", 300.0, 50);

        Produto camiseta = new Produto("QIX", 150.0, 0);

        System.out.println("===Antes===");
        tenis.exibirDetalhes();
        System.out.println("---");
        camiseta.exibirDetalhes();
        System.out.println("===Depois de adicionar 10 itens no tenis===");
        tenis.adicionarEstoque(10);
        tenis.exibirDetalhes();
        System.out.println("---");
        camiseta.exibirDetalhes();
        System.out.println("---");
        System.out.println("===Tentando vender 1 camiseta===");
        if (camiseta.removerEstoque(1)) {
            System.out.println("Pedido criado");
        } else {
            System.out.println("Quantidade indisponível");
        }

        tenis.exibirDetalhes();
        System.out.println("---");
        camiseta.exibirDetalhes();
        System.out.println("---");
        System.out.println("=== Valor em estoque ===");
        System.out.println("Valor em estoque de camiseta: " + camiseta.valorEmEstoque());
        System.out.println("Valor em estoque de tenis: " + tenis.valorEmEstoque());

    }
}
