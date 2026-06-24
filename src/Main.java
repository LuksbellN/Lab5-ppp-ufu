void main() {
    CarrinhoCompras carrinho = new CarrinhoCompras();

    carrinho.adicionaItem(new Item("Notebook", 3500.00, 1));
    carrinho.adicionaItem(new Item("Mouse", 100.00, 2));
    carrinho.adicionaItem(new Item("Teclado", 250.00, 1));

    System.out.println("Total do carrinho: R$ " + carrinho.calculaTotal());

    carrinho.setPagamentoStrategy(new PixPagamento());
    carrinho.realizarPagamento();

    System.out.println();

    carrinho.setPagamentoStrategy(new CartaoPagamento());
    carrinho.realizarPagamento();

    System.out.println();

    carrinho.setPagamentoStrategy(new BoletoPagamento());
    carrinho.realizarPagamento();
}
