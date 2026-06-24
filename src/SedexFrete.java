public class SedexFrete implements FreteStrategy {
    @Override
    public double calcular(double pesoTotal) {
        return 20.0 + (pesoTotal * 8.0);
    }
}
