import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Estoque estoque = new Estoque();
        // O Java tentará ler digitacao.txt na raiz do projeto
        try (Scanner scanner = new Scanner(new File("digitacao.txt"))) {
            while (scanner.hasNextLine()) {
                String linha = scanner.nextLine();
                if (linha.trim().isEmpty()) continue;
                String[] d = linha.split(";");
                int op = Integer.parseInt(d[0]);

                switch (op) {
                    case 1 -> estoque.cadastrar(new Produto(d[1], Integer.parseInt(d[2]), Double.parseDouble(d[3].replace(",", ".")), d[4], Integer.parseInt(d[5])));
                    case 2 -> estoque.listar();
                    case 3 -> estoque.filtrarPorCategoria(d[1]);
                    case 4 -> estoque.ordenarPorNome();
                    case 5 -> estoque.remover(d[1]);
                    case 6 -> estoque.atualizarPreco(d[1], Double.parseDouble(d[2].replace(",", ".")));
                    case 7 -> estoque.relatorioPorCategoria();
                }
            }
        } catch (Exception e) {
            System.out.println("ERRO: " + e.getMessage());
            System.out.println("Verifique se o arquivo digitacao.txt foi criado FORA da pasta src.");
        }
    }
}