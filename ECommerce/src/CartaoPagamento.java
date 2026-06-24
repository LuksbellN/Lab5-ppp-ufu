public class CartaoPagamento implements PagamentoStrategy {

    @Override
    public void pagar(double valor) {
        double valorComTaxa = valor * 1.03;

        System.out.println("Pagamento via Cartão de Crédito selecionado.");
        System.out.println("Taxa de 3% aplicada.");
        System.out.println("Valor final: R$ " + valorComTaxa);
        System.out.println("Processando pagamento no cartão...");
    }
}
