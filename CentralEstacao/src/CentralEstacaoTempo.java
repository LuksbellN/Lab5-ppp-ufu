import java.util.ArrayList;
import java.util.List;

public class CentralEstacaoTempo {
    private double temperatura;
    private double umidadeRelativa;
    private double rajadaVento;

    private List<Observador> observadores;

    public CentralEstacaoTempo() {
        this.observadores = new ArrayList<>();
    }

    public void adicionarObservador(Observador observador) {
        observadores.add(observador);
    }

    public void removerObservador(Observador observador) {
        observadores.remove(observador);
    }

    public void atualizarDados(double temperatura, double umidadeRelativa, double rajadaVento) {
        this.temperatura = temperatura;
        this.umidadeRelativa = umidadeRelativa;
        this.rajadaVento = rajadaVento;

        notificarObservadores();
    }

    private void notificarObservadores() {
        for (Observador observador : observadores) {
            observador.atualizar(temperatura, umidadeRelativa, rajadaVento);
        }
    }
}