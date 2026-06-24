public class AeroportoUberlandia implements Observador {

    @Override
    public void atualizar(double temperatura, double umidadeRelativa, double rajadaVento) {
        System.out.println("Aeroporto de Uberlândia recebeu os dados.");

        if (rajadaVento > 40) {
            System.out.println("ALERTA AEROPORTO: Rajadas de vento fortes: "
                    + rajadaVento + " km/h");
        } else {
            System.out.println("Rajadas de vento dentro do limite: "
                    + rajadaVento + " km/h");
        }
    }
}