public class Investidor implements ObservadorAcao {
    private String nome;
    private double limiteMinimo;
    private double limiteMaximo;
    private int quantidadeAcoes;
    private AcaoBroker acaoBroker;

    public Investidor(String nome, double limiteMinimo, double limiteMaximo, int quantidadeAcoes, AcaoBroker acaoBroker) {
        this.nome = nome;
        this.limiteMinimo = limiteMinimo;
        this.limiteMaximo = limiteMaximo;
        this.quantidadeAcoes = quantidadeAcoes;
        this.acaoBroker = acaoBroker;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public void atualizar(Acao acao, double novoPreco) {
        System.out.println(nome + " foi notificado. Acao: "
                + acao.getCodigo() + " | Novo preco: R$ " + novoPreco);

        if (novoPreco >= limiteMaximo) {
            System.out.println(nome + ": preco maximo atingido. Solicitando venda.");
            acaoBroker.vender(this, acao, quantidadeAcoes);
        } else if (novoPreco <= limiteMinimo) {
            System.out.println(nome + ": preco minimo atingido. Solicitando compra.");
            acaoBroker.comprar(this, acao, 10);
        } else {
            System.out.println(nome + ": preco dentro dos limites. Nenhuma acao tomada.");
        }
    }
}