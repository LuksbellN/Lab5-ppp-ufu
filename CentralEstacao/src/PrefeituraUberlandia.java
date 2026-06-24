public class PrefeituraUberlandia implements Observador {

    @Override
    public void atualizar(double temperatura, double umidadeRelativa, double rajadaVento) {
        System.out.println("Prefeitura de Uberlândia recebeu os dados.");

        if (umidadeRelativa < 30) {
            System.out.println("ALERTA DEFESA CIVIL: Umidade relativa do ar muito baixa: "
                    + umidadeRelativa + "%");
        } else {
            System.out.println("Umidade relativa do ar dentro do esperado: "
                    + umidadeRelativa + "%");
        }
    }
}