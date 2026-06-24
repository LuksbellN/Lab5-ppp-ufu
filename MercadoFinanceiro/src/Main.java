public class Main {
    public static void main(String[] args) {
        AcaoBroker broker = new AcaoBroker();

        Acao acaoPetrobras = new Acao("PETR4", 32.00);

        Investidor investidor1 = new Investidor("Lucas", 28.00, 38.00, 100, broker);
        Investidor investidor2 = new Investidor("Maria", 30.00, 35.00, 50, broker);

        acaoPetrobras.adicionarInvestidor(investidor1);
        acaoPetrobras.adicionarInvestidor(investidor2);

        System.out.println("Primeira alteracao de preco:");
        acaoPetrobras.alterarPreco(33.00);

        System.out.println();

        System.out.println("Segunda alteracao de preco:");
        acaoPetrobras.alterarPreco(36.00);

        System.out.println();

        System.out.println("Terceira alteracao de preco:");
        acaoPetrobras.alterarPreco(27.00);
    }
}