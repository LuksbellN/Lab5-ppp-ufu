public class AcaoBroker {

    public void comprar(Investidor investidor, Acao acao, int quantidade) {
        System.out.println("BROKER: Comprando " + quantidade + " acoes de "
                + acao.getCodigo() + " para " + investidor.getNome());
    }

    public void vender(Investidor investidor, Acao acao, int quantidade) {
        System.out.println("BROKER: Vendendo " + quantidade + " acoes de "
                + acao.getCodigo() + " de " + investidor.getNome());
    }
}