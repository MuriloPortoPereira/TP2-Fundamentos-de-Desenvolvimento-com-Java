import java.time.LocalDateTime;

public class Pedido {
    public static int totalPedidos = 0;

    private String codigo;
    private double peso;
    private Endereco endereco;
    private LocalDateTime dataCriacao;
    private Prioridade prioridade;

    public Pedido(String codigo, double peso, Endereco endereco, Prioridade prioridade) {
        this.codigo = codigo;
        this.peso = peso;
        this.endereco = endereco;
        this.dataCriacao = LocalDateTime.now();
        this.prioridade = prioridade;
        totalPedidos++;
    }

    public Pedido(String codigo, double peso, Endereco endereco) {
        this(codigo, peso, endereco, Prioridade.PADRAO);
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
                + " | Endereço: " + endereco.obterDescricao()
                + " | Criado em: " + dataCriacao
                + " | Prioridade: " + prioridade;
    }
}