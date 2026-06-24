void main() {
    CarrinhoCompras carrinho = new CarrinhoCompras();

    carrinho.adicionaItem(new Item("Notebook", 3500.00, 1, 2.0));
    carrinho.adicionaItem(new Item("Mouse", 100.00, 2, 0.3));
    carrinho.adicionaItem(new Item("Teclado", 250.00, 1, 0.8));

    carrinho.setFreteStrategy(new SedexFrete());
    carrinho.setPagamentoStrategy(new PixPagamento());

    carrinho.realizarPagamento();

    System.out.println();

    carrinho.setFreteStrategy(new NormalFrete());
    carrinho.setPagamentoStrategy(new CartaoPagamento());

    carrinho.realizarPagamento();
}
