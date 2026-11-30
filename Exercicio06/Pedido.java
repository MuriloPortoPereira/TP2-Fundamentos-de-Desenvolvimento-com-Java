public class Pedido {
    String codigo;
    double peso;
    String destino;

    public Pedido(String codigo, double peso, String destino) {
        this.codigo = codigo;
        this.peso = peso;
        this.destino = destino;
    }

    public Pedido(String codigo, double peso) {
        this.codigo = codigo;
        this.peso = peso;
        this.destino = "Destino não informado";
    }

    public void exibirDados() {
        System.out.println("Código: " + codigo);
        System.out.println("Peso: " + peso);
        System.out.println("Destino: " + destino);
    }
}