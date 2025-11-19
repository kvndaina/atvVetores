import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantidade de produtos para cadastrar: ");
        int quantidade = sc.nextInt();
        sc.nextLine();

        Produto[] produtos = new Produto[quantidade];


        for (int i = 0; i < quantidade; i++) {
            System.out.println("\nCadastro do produto " + (i + 1));

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Preço: ");
            double preco = sc.nextDouble();
            sc.nextLine();

            produtos[i] = new Produto(nome, preco);
        }

        System.out.println("\n===== Lista de Produtos =====");
        for (Produto p : produtos) {
            p.imprimirInformacoes();
        }


        Produto maisCaro = produtos[0];
        for (Produto p : produtos) {
            if (p.getPreco() > maisCaro.getPreco()) {
                maisCaro = p;
            }
        }

        System.out.println("\n===== Produto Mais Caro =====");
        System.out.println("Nome: " + maisCaro.getNome());
        System.out.println("Preço: R$ " + maisCaro.getPreco());
    }
}
