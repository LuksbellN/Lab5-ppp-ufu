public class Main {
    public static void main(String[] args) {
        CentralEstacaoTempo cet = new CentralEstacaoTempo();

        PrefeituraUberlandia prefeitura = new PrefeituraUberlandia();
        AeroportoUberlandia aeroporto = new AeroportoUberlandia();

        cet.adicionarObservador(prefeitura);
        cet.adicionarObservador(aeroporto);

        System.out.println("Primeira atualização:");
        cet.atualizarDados(32.5, 25.0, 35.0);

        System.out.println();

        System.out.println("Segunda atualização:");
        cet.atualizarDados(28.0, 45.0, 55.0);
    }
}