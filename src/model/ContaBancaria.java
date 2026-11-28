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

    public void setStatus(StatusConta status) {
        this.status = status;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public ContaBancaria(UUID id, String numeroConta, String agencia, BigDecimal saldo, StatusConta status, LocalDateTime dataCriacao) {
        this.id = id;
        this.numeroConta = numeroConta;
        this.agencia = agencia;
        this.saldo = saldo;
        this.status = status;
        this.dataCriacao = dataCriacao;
    }

    public void depositar(BigDecimal valor) {
        this.saldo = this.saldo.add(valor);
    }

    public void sacar(BigDecimal valor) {
        this.saldo = this.saldo.subtract(valor);
    }

    public BigDecimal consultarSaldo() {
        return this.saldo;
    }

    public void bloquear(){
        this.status = StatusConta.BLOQUEADA;
    }

    public void ativar(){
        this.status = StatusConta.ATIVA;
    }

    public void encerrar(){
        this.status = StatusConta.ENCERRADA;
    }

    @Override
    public String toString() {
        return "ContaBancaria{" +
                "id=" + id +
                ", numeroConta='" + numeroConta + '\'' +
                ", agencia='" + agencia + '\'' +
                ", saldo=" + saldo +
                ", status=" + status +
                ", dataCriacao=" + dataCriacao +
                '}';
    }
}
