import java.time.LocalDateTime;

public class Pedido {
    private String codigo;
    private double peso;
    private String destino;
    private LocalDateTime dataCriacao;
    private Prioridade prioridade;

    public Pedido(String codigo, double peso, String destino, Prioridade prioridade) {
        this.codigo = codigo;
        this.peso = peso;
        this.destino = destino;
        this.dataCriacao = LocalDateTime.now();
        this.prioridade = prioridade;
    }

    public Pedido(String codigo, double peso, String destino) {
        this(codigo, peso, destino, Prioridade.PADRAO);
    }

    public Pedido(String codigo, double peso) {
        this(codigo, peso, "Destino não informado", Prioridade.PADRAO);
    }

    public String getCodigo() {
        return codigo;
    }

    public Prioridade getPrioridade() {
        return prioridade;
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
                + " | Criado em: " + dataCriacao
                + " | Prioridade: " + prioridade;
    }
}