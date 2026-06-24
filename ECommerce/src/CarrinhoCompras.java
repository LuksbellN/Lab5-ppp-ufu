import java.util.ArrayList;

public class CarrinhoCompras{
    private boolean pago;
    private ArrayList<Item> items;
    private PagamentoStrategy pagamentoStrategy;
    private FreteStrategy freteStrategy;

    public CarrinhoCompras() {
        items = new ArrayList<Item>();
        pago = false;
    }

    public void adicionaItem(Item product) {
        int indiceEncontrado = -1;

        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getNome() == product.nome) {
                indiceEncontrado = i;
                break;
            }
        }

        if (indiceEncontrado == -1) {
            items.add(product);
        } else {
            items.get(indiceEncontrado).quantidade = items.get(indiceEncontrado).getQuantidade() + 1;
        }

    }
    public void removeItem(String nome) {
        items.removeIf(item -> item.nome == nome);
    }
    public double calculaTotal() {
        double total = 0;
        for (Item item : items) {
            total += item.calcularSubtotal();
        }

        return total;
    }

    public void setPagamentoStrategy(PagamentoStrategy pagamentoStrategy) {
        this.pagamentoStrategy = pagamentoStrategy;
    }

    public void setFreteStrategy(FreteStrategy freteStrategy) {
        this.freteStrategy = freteStrategy;
    }

    public double calcularPesoTotal() {
        double pesoTotal = 0;

        for (Item item : items) {
            pesoTotal += item.calcularPesoTotal();
        }

        return pesoTotal;
    }
    public double calcularFrete() {
        if (freteStrategy == null) {
            System.out.println("Nenhuma estratégia de frete selecionada.");
            return 0;
        }

        double pesoTotal = calcularPesoTotal();
        return freteStrategy.calcular(pesoTotal);
    }

    public void realizarPagamento() {
        if (pagamentoStrategy == null) {
            System.out.println("Nenhuma forma de pagamento selecionada.");
            return;
        }
        items = new ArrayList<Item>();

        double totalProdutos = calculaTotal();
        double valorFrete = calcularFrete();
        double totalFinal = totalProdutos + valorFrete;

        System.out.println("Total dos produtos: R$ " + totalProdutos);
        System.out.println("Valor do frete: R$ " + valorFrete);
        System.out.println("Total final: R$ " + totalFinal);

        pagamentoStrategy.pagar(totalFinal);
        pago = true;
    }


}
