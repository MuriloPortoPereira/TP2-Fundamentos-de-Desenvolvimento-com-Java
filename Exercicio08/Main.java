public class Main {
    public static void main(String[] args) {
        Pedido pedido1 = new Pedido("ABC1234", 2.5, "São Paulo");
        Pedido pedido2 = new Pedido("DEF5678", 1.8, "Rio de Janeiro");
        Pedido pedido3 = new Pedido("XYZ0001", 3.0);
        Pedido pedido4 = new Pedido("GHI2345", 4.2, "Curitiba");
        Pedido pedido5 = new Pedido("JKL6789", 1.5);

        System.out.println(pedido1.obterDescricao());
        System.out.println(pedido2.obterDescricao());
        System.out.println(pedido3.obterDescricao());
        System.out.println(pedido4.obterDescricao());
        System.out.println(pedido5.obterDescricao());

        System.out.println();
        System.out.println("Peso antes da tentativa: " + pedido1.getPeso());

        boolean alterouPeso = pedido1.setPeso(-5.0);

        System.out.println("Alteração aceita: " + alterouPeso);
        System.out.println("Peso depois da tentativa: " + pedido1.getPeso());
    }
}