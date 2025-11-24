import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Estoque {
    private List<Produto> produtos = new ArrayList<>();

    public void cadastrar(Produto p) {
        produtos.add(p);
        System.out.println("Cadastrado: " + p.getNome());
    }

    public void listar() {
        System.out.println("\n--- LISTAGEM ---");
        if (produtos.isEmpty()) System.out.println("Vazio.");
        else produtos.forEach(System.out::println);
    }

    public void filtrarPorCategoria(String cat) {
        System.out.println("\n--- FILTRO: " + cat + " ---");
        produtos.stream().filter(p -> p.getCategoria().equalsIgnoreCase(cat)).forEach(System.out::println);
    }

    public void ordenarPorNome() {
        produtos.sort(Comparator.comparing(Produto::getNome));
        System.out.println("Ordenado por nome.");
        listar();
    }

    public void remover(String nome) {
        produtos.removeIf(p -> p.getNome().equalsIgnoreCase(nome));
        System.out.println("Tentativa de remover: " + nome);
    }

    public void atualizarPreco(String nome, double novoPreco) {
        for (Produto p : produtos) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                p.setPreco(novoPreco);
                System.out.println("Preço de " + nome + " alterado.");
                return;
            }
        }
    }

    public void relatorioPorCategoria() {
        if (produtos.isEmpty()) return;
        produtos.sort(Comparator.comparing(Produto::getCategoria));
        System.out.println("\n--- RELATÓRIO FINAL ---");
        
        String catAtual = "";
        double subtotal = 0, totalGeral = 0;

        for (Produto p : produtos) {
            if (!p.getCategoria().equals(catAtual)) {
                if (!catAtual.isEmpty()) System.out.printf("   >> Subtotal %s: R$ %.2f\n\n", catAtual, subtotal);
                catAtual = p.getCategoria();
                subtotal = 0;
                System.out.println("Categoria: " + catAtual);
            }
            System.out.printf("   - %-15s (R$ %.2f)\n", p.getNome(), p.getValorTotal());
            subtotal += p.getValorTotal();
            totalGeral += p.getValorTotal();
        }
        System.out.printf("   >> Subtotal %s: R$ %.2f\n", catAtual, subtotal);
        System.out.println("-------------------------------");
        System.out.printf("TOTAL GERAL EM ESTOQUE: R$ %.2f\n", totalGeral);
    }
}