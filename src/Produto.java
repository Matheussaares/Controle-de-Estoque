public class Produto {
    private String nome;
    private int quantidade;
    private double preco;
    private String categoria;
    private int qtdMinima;

    public Produto(String nome, int quantidade, double preco, String categoria, int qtdMinima) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.preco = preco;
        this.categoria = categoria;
        this.qtdMinima = qtdMinima;
    }

    public String getNome() { return nome; }
    public String getCategoria() { return categoria; }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }
    public int getQuantidade() { return quantidade; }

    public double getValorTotal() { return quantidade * preco; }

    @Override
    public String toString() {
        return String.format("%-15s | Qtd: %d | R$ %.2f | Cat: %s", nome, quantidade, preco, categoria);
    }
}