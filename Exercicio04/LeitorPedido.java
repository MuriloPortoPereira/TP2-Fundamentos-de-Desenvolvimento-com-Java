import java.util.Scanner;

public class LeitorPedido {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o pedido (codigo;peso;destino): ");
        String linha = scanner.nextLine();

        if (linha.isBlank()) {
            System.out.println("Erro: a linha do pedido está vazia.");
            return;
        }

        String[] campos = linha.split(";", -1);

        if (campos.length != 3) {
            System.out.println("Erro: o pedido precisa ter três campos separados por ;.");
            return;
        }

        if (campos[0].isBlank()) {
            System.out.println("Erro: o código está vazio.");
            return;
        }

        if (campos[1].isBlank()) {
            System.out.println("Erro: o peso está vazio.");
            return;
        }

        if (campos[2].isBlank()) {
            System.out.println("Erro: o destino está vazio.");
            return;
        }

        System.out.println("Código: " + campos[0].trim());
        System.out.println("Peso: " + campos[1].trim());
        System.out.println("Destino: " + campos[2].trim());
    }
}