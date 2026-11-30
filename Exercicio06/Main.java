public class Main {
    public static void main(String[] args) {
        Pedido pedido1 = new Pedido("ABC1234", 2.5, "São Paulo");
        Pedido pedido2 = new Pedido("DEF5678", 1.8, "Rio de Janeiro");
        Pedido pedido3 = new Pedido("XYZ0001", 3.0);

        System.out.println("Pedido 1");
        pedido1.exibirDados();

        System.out.println();

        System.out.println("Pedido 2");
        pedido2.exibirDados();

        System.out.println();

        System.out.println("Pedido 3");
        pedido3.exibirDados();
    }
}