public class BoletoPagamento implements PagamentoStrategy{
    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento via boleto bancário selecionado.");
        System.out.println("Valor final: R$ " + valor);
        System.out.println("Gerando boleto bancário...");
    }
}
