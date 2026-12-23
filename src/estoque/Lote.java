package estoque;

import java.time.LocalDate;
import java.util.Objects;

public class Lote {

    private String id;
    private Produto produto;
    private int quantidadeInicial;
    private int quantidadeAtual;
    private LocalDate dataDeEntrada;
    private LocalDate dataDeValidade;
    private StatusLote statusLote;

    public Lote(
            String id,
            Produto produto,
            int quantidadeInicial,
            LocalDate dataDeEntrada,
            LocalDate dataDeValidade
    ) {
        if (quantidadeInicial <= 0) {
            throw new IllegalArgumentException("quantidadeInicial deve ser maior que zero.");
        }
        if (dataDeEntrada != null && dataDeValidade != null && dataDeValidade.isBefore(dataDeEntrada)) {
            throw new IllegalArgumentException("dataDeValidade não pode ser anterior a dataDeEntrada.");
        }

        this.id = id;
        this.produto = produto;
        this.quantidadeInicial = quantidadeInicial;
        this.quantidadeAtual = quantidadeInicial;
        this.dataDeEntrada = dataDeEntrada;
        this.dataDeValidade = dataDeValidade;
        this.statusLote = StatusLote.ATIVO;
    }

    public String getId() {
        return id;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidadeInicial() {
        return quantidadeInicial;
    }

    public int getQuantidadeAtual() {
        return quantidadeAtual;
    }

    public LocalDate getDataDeEntrada() {
        return dataDeEntrada;
    }

    public LocalDate getDataDeValidade() {
        return dataDeValidade;
    }

    public StatusLote getStatusLote() {
        return statusLote;
    }

    public void setQuantidadeAtual(int quantidadeAtual) {
        if (quantidadeAtual < 0 || quantidadeAtual > this.quantidadeInicial) {
            throw new IllegalArgumentException("quantidadeAtual fora dos limites do lote.");
        }
        this.quantidadeAtual = quantidadeAtual;
        if (this.quantidadeAtual == 0 && this.statusLote == StatusLote.ATIVO) {
            this.statusLote = StatusLote.ESGOTADO;
        }
    }

    public void setStatusLote(StatusLote statusLote) {
        this.statusLote = Objects.requireNonNull(statusLote, "statusLote não pode ser nulo.");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Lote outro = (Lote) o;
        return Objects.equals(this.id, outro.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    @Override
    public String toString() {
        String produtoId = (produto != null) ? produto.getId() : null;
        return "Lote{" +
                "id='" + id + '\'' +
                ", produtoId='" + produtoId + '\'' +
                ", quantidadeInicial=" + quantidadeInicial +
                ", quantidadeAtual=" + quantidadeAtual +
                ", dataDeEntrada=" + dataDeEntrada +
                ", dataDeValidade=" + dataDeValidade +
                ", statusLote=" + statusLote +
                '}';
    }
}