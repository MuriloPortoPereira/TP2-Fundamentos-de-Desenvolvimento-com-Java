import java.util.Scanner;

public class ResumoDiario {

    public static void exibirResumo(int totalPedidos, double pesoMedio) {
        System.out.printf(
                "Pedidos: %5d | Peso médio: %.2f%n",
                totalPedidos,
                pesoMedio
        );
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Primeiro dia");
        System.out.print("Total de pedidos: ");
        int total1 = scanner.nextInt();
        System.out.print("Peso médio: ");
        double peso1 = scanner.nextDouble();
        exibirResumo(total1, peso1);

        System.out.println("Segundo dia");
        System.out.print("Total de pedidos: ");
        int total2 = scanner.nextInt();
        System.out.print("Peso médio: ");
        double peso2 = scanner.nextDouble();
        exibirResumo(total2, peso2);
    }
}