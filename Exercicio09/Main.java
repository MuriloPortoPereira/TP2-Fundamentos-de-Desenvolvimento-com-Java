public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido(
                "ABC1234", 2.5, "São Paulo", Prioridade.URGENTE
        );

        System.out.println(pedido.obterDescricao());

        DespachoPedido despacho = new DespachoPedido(
                pedido.getCodigo(), pedido.getPrioridade()
        );

        System.out.println("Despacho: " + despacho);
    }
}