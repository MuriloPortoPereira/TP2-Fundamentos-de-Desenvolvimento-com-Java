import java.time.LocalDateTime;

public class Pedido {
    private String codigo;
    private double peso;
    private String destino;
    private LocalDateTime dataCriacao;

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

    public double getPeso() {
        return peso;
    }

    public boolean setPeso(double novoPeso) {
        if (novoPeso <= 0) {
            return false;
        }

        this.peso = novoPeso;
        return true;
    }

    public String obterDescricao() {
        return "Código: " + codigo
                + " | Peso: " + peso
                + " | Destino: " + destino
                + " | Criado em: " + dataCriacao;
    }
}