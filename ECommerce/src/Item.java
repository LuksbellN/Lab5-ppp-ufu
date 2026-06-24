public class Item {
    public String nome;
    public double preco;
    public int quantidade;
    private double peso;

    public Item(String nome, double preco, int quantidade, double peso) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.peso = peso;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }
    public double getPeso() { return peso; }

    public double calcularSubtotal() {
        return preco * quantidade;
    }

    public double calcularPesoTotal() {
        return peso * quantidade;
    }
}