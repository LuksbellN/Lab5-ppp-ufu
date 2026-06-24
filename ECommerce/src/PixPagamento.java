public class PixPagamento implements PagamentoStrategy {

    @Override
    public void pagar(double valor) {
        double valorComDesconto = valor * 0.95;

        System.out.println("Pagamento via Pix selecionado.");
        System.out.println("Desconto de 5% aplicado.");
        System.out.println("Valor final: R$ " + valorComDesconto);
        System.out.println("Gerando QR Code Pix...");
    }
}
