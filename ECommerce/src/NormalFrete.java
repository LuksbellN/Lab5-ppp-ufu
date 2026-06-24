public class NormalFrete implements FreteStrategy {
    @Override
    public double calcular(double pesoTotal) {
        return 10.0 + (pesoTotal * 4.0);
    }
}
