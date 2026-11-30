public class Main {
    public static void main(String[] args) {
        Endereco endereco1 = new Endereco("Rua A", "São Paulo");
        Endereco endereco2 = new Endereco("Rua B", "Rio de Janeiro");
        Endereco endereco3 = new Endereco("Rua C", "Curitiba");
        Endereco endereco4 = new Endereco("Rua D", "Belo Horizonte");

        Pedido pedido1 = new Pedido("ABC1234", 2.5, endereco1, Prioridade.URGENTE);
        Pedido pedido2 = new Pedido("DEF5678", 1.8, endereco2, Prioridade.PADRAO);
        Pedido pedido3 = new Pedido("GHI2345", 4.2, endereco3, Prioridade.LEVE);
        Pedido pedido4 = new Pedido("JKL6789", 1.5, endereco4);

        System.out.println(pedido1.obterDescricao());
        System.out.println(pedido2.obterDescricao());
        System.out.println(pedido3.obterDescricao());
        System.out.println(pedido4.obterDescricao());

        System.out.println("Total de pedidos criados: " + Pedido.totalPedidos);
    }
}