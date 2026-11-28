package model;

import enums.StatusTransacao;
import enums.TipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Transacao {

    private final UUID id;
    private BigDecimal valor;
    private TipoTransacao tipoTransacao;
    private StatusTransacao statusTransacao = StatusTransacao.PENDENTE;
    private String descricao;
    private final LocalDateTime dataCriacao;

    private ContaBancaria contaOrigem;
    private ContaBancaria contaDestinatario;

    public Transacao(UUID id, BigDecimal valor, TipoTransacao tipoTransacao, StatusTransacao statusTransacao, String descricao, LocalDateTime dataCriacao) {
        this.id = id;
        this.valor = valor;
        this.tipoTransacao = tipoTransacao;
        this.statusTransacao = statusTransacao;
        this.descricao = descricao;
        this.dataCriacao = dataCriacao;
    }

    public UUID getId() {
        return id;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public TipoTransacao getTipoTransacao() {
        return tipoTransacao;
    }

    public void setTipoTransacao(TipoTransacao tipoTransacao) {
        this.tipoTransacao = tipoTransacao;
    }

    public StatusTransacao getStatusTransacao() {
        return statusTransacao;
    }

    public void setStatusTransacao(StatusTransacao statusTransacao) {
        this.statusTransacao = statusTransacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void concluir() {
        this.statusTransacao = StatusTransacao.CONCLUIDA;
    }

    public void cancelar() {
        this.statusTransacao = StatusTransacao.FALHOU;
    }

    public void estornar() {
        this.statusTransacao = StatusTransacao.ESTORNADA;
    }
}
