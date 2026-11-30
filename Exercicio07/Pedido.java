import java.time.LocalDateTime;

public class Pedido {
    String codigo;
    double peso;
    String destino;
    LocalDateTime dataCriacao;

    public Pedido(String codigo, double peso, String destino) {
        this.codigo = codigo;
        this.peso = peso;
        this.destino = destino;
        this.dataCriacao = LocalDateTime.now();
    }

    public Pedido(String codigo, double peso) {
        this.codigo = codigo;
        this.peso = peso;
        this.destino = "Destino não informado";
        this.dataCriacao = LocalDateTime.now();
    }

    public String obterDescricao() {
        return "Código: " + codigo
                + " | Peso: " + peso
                + " | Destino: " + destino
                + " | Criado em: " + dataCriacao;
    }
}