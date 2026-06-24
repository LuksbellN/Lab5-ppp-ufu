import java.util.ArrayList;
import java.util.List;

public class Acao {
    private String codigo;
    private double preco;
    private List<ObservadorAcao> investidores;

    public Acao(String codigo, double preco) {
        this.codigo = codigo;
        this.preco = preco;
        this.investidores = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPreco() {
        return preco;
    }

    public void adicionarInvestidor(ObservadorAcao investidor) {
        investidores.add(investidor);
    }

    public void removerInvestidor(ObservadorAcao investidor) {
        investidores.remove(investidor);
    }

    public void alterarPreco(double novoPreco) {
        this.preco = novoPreco;
        notificarInvestidores();
    }

    private void notificarInvestidores() {
        for (ObservadorAcao investidor : investidores) {
            investidor.atualizar(this, preco);
        }
    }
}