package model;

import enums.StatusConta;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public abstract class ContaBancaria {

    private final UUID id;
    private final String numeroConta;
    private final String agencia;
    private BigDecimal saldo;
    private StatusConta status;
    private final LocalDateTime dataCriacao;
    private final Cliente cliente;

    public ContaBancaria(
            UUID id,
            String numeroConta,
            String agencia,
            BigDecimal saldo,
            StatusConta status,
            Cliente cliente
    ) {
        this(id, numeroConta, agencia, saldo, status, LocalDateTime.now(), cliente);
    }

    public ContaBancaria(
            UUID id,
            String numeroConta,
            String agencia,
            BigDecimal saldo,
            StatusConta status,
            LocalDateTime dataCriacao,
            Cliente cliente
    ) {
        if (id == null || numeroConta == null || agencia == null || saldo == null || status == null || dataCriacao == null || cliente == null) {
            throw new IllegalArgumentException("Os parâmetros da conta não podem ser nulos.");
        }
        if (numeroConta.isBlank() || agencia.isBlank()) {
            throw new IllegalArgumentException("O número da conta e a agência devem ser preenchidos.");
        }
        if (saldo.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O saldo inicial não pode ser negativo.");
        }

        this.id = id;
        this.numeroConta = numeroConta;
        this.agencia = agencia;
        this.saldo = saldo;
        this.status = status;
        this.dataCriacao = dataCriacao;
        this.cliente = cliente;
    }

    public void depositar(BigDecimal valor) {
        if (status != StatusConta.ATIVA) {
            throw new IllegalArgumentException("Não é possível realizar a operação pois a conta não está ativa.");
        }
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor do depósito deve ser maior que zero.");
        }

        this.saldo = this.saldo.add(valor);
    }

    public void sacar(BigDecimal valor) {
        if (status != StatusConta.ATIVA) {
            throw new IllegalArgumentException("Não é possível realizar a operação pois a conta não está ativa.");
        }
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor do saque deve ser maior que zero.");
        }
        if (valor.compareTo(this.saldo) > 0) {
            throw new IllegalArgumentException("Saldo insuficiente para realizar o saque.");
        }

        this.saldo = this.saldo.subtract(valor);
    }

    public void bloquear() {
        if (status == StatusConta.ENCERRADA) {
            throw new IllegalArgumentException("Uma conta encerrada não pode ser bloqueada.");
        }

        this.status = StatusConta.BLOQUEADA;
    }

    public void ativar() {
        if (status == StatusConta.ENCERRADA) {
            throw new IllegalArgumentException("Uma conta encerrada não pode ser reativada.");
        }

        this.status = StatusConta.ATIVA;
    }

    public void encerrar() {
        if (status == StatusConta.ATIVA || status == StatusConta.BLOQUEADA) {
            this.status = StatusConta.ENCERRADA;
        }
    }

    public UUID getId() {
        return id;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public String getAgencia() {
        return agencia;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public StatusConta getStatus() {
        return status;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public Cliente getCliente() {
        return cliente;
    }

    @Override
    public String toString() {
        return String.format(
                "ContaBancaria{id=%s, numeroConta='%s', agencia='%s', saldo=%s, status=%s, dataCriacao=%s}",
                id,
                numeroConta,
                agencia,
                saldo,
                status,
                dataCriacao
        );
    }
}