import java.util.ArrayList;

public class CarrinhoCompras{
    private boolean pago;
    private ArrayList<Item> items;
    private PagamentoStrategy pagamentoStrategy;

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

    public void realizarPagamento() {
        if (pagamentoStrategy == null) {
            System.out.println("Nenhuma forma de pagamento selecionada.");
            return;
        }
        items = new ArrayList<Item>();

        pago = true;
        double total = calculaTotal();
        pagamentoStrategy.pagar(total);
    }

    public double calculaFrete() {

    }
}
