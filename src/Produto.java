public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public void imprimirInformacoes() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("-----------------------");
    }

    public double getPreco() {
        return preco;
    }

    public String getNome() {
        return nome;
    }
}
