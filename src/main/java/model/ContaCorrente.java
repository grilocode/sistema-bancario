package model;

import enums.StatusConta;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class ContaCorrente extends ContaBancaria{

    private BigDecimal limiteChequeEspecial;

    public ContaCorrente(UUID id, String numeroConta, String agencia, BigDecimal saldo, StatusConta status, LocalDateTime dataCriacao, BigDecimal limiteChequeEspecial) {
        super(id, numeroConta, agencia, saldo, status, dataCriacao);

        if (limiteChequeEspecial == null || limiteChequeEspecial.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O limite do cheque especial não pode ser nulo ou negativo.");
        }

        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    public BigDecimal getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    public BigDecimal consultarSaldoDisponivel() {
        return getSaldo().add(limiteChequeEspecial);
    }
}
