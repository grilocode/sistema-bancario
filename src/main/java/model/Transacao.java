package model;

import enums.StatusTransacao;
import enums.TipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Transacao {

    private final UUID id;
    private final BigDecimal valor;
    private final TipoTransacao tipoTransacao;
    private StatusTransacao statusTransacao = StatusTransacao.PENDENTE;
    private final String descricao;
    private final LocalDateTime dataCriacao;
    private final ContaBancaria contaOrigem;
    private final ContaBancaria contaDestinatario;

    public Transacao(
            UUID id,
            BigDecimal valor,
            TipoTransacao tipoTransacao,
            StatusTransacao statusTransacao,
            String descricao,
            LocalDateTime dataCriacao,
            ContaBancaria contaOrigem,
            ContaBancaria contaDestinatario
    ) {
        if (id == null) {
            throw new IllegalArgumentException("O ID da transação não pode ser nulo.");
        }
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor da transação deve ser maior que zero.");
        }
        if (tipoTransacao == null) {
            throw new IllegalArgumentException("O tipo da transação não pode ser nulo.");
        }
        if (statusTransacao == null) {
            throw new IllegalArgumentException("O status da transação não pode ser nulo.");
        }
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("A descrição da transação não pode ser vazia.");
        }
        if (dataCriacao == null) {
            throw new IllegalArgumentException("A data de criação não pode ser nula.");
        }

        switch (tipoTransacao) {
            case DEPOSITO:
                if (contaDestinatario == null) {
                    throw new IllegalArgumentException("A conta de destino não deve ser nula.");
                }
                break;

            case SAQUE:
                if (contaOrigem == null) {
                    throw new IllegalArgumentException("A conta de origem não deve ser nula.");
                }
                break;

            case TRANSFERENCIA:
                if (contaOrigem == null || contaDestinatario == null) {
                    throw new IllegalArgumentException("A conta de origem e a conta de destino não podem ser nulas.");
                }
                break;
        }

        this.id = id;
        this.valor = valor;
        this.tipoTransacao = tipoTransacao;
        this.statusTransacao = statusTransacao;
        this.descricao = descricao;
        this.dataCriacao = dataCriacao;
        this.contaOrigem = contaOrigem;
        this.contaDestinatario = contaDestinatario;
    }

    public void concluir() {
        if (statusTransacao != StatusTransacao.PENDENTE) {
            throw new IllegalArgumentException("A transação não pode ser concluída.");
        }

        this.statusTransacao = StatusTransacao.CONCLUIDA;
    }

    public void cancelar() {
        if (statusTransacao != StatusTransacao.PENDENTE) {
            throw new IllegalArgumentException("A transação não pode ser cancelada.");
        }

        this.statusTransacao = StatusTransacao.FALHOU;
    }

    public void estornar() {
        if (statusTransacao != StatusTransacao.CONCLUIDA) {
            throw new IllegalArgumentException("A transação não pode ser estornada.");
        }

        this.statusTransacao = StatusTransacao.ESTORNADA;
    }

    public UUID getId() {
        return id;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public TipoTransacao getTipoTransacao() {
        return tipoTransacao;
    }

    public StatusTransacao getStatusTransacao() {
        return statusTransacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public ContaBancaria getContaOrigem() {
        return contaOrigem;
    }

    public ContaBancaria getContaDestinatario() {
        return contaDestinatario;
    }
}