package model;

import enums.StatusConta;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class ContaCorrente extends ContaBancaria {

    private final BigDecimal limiteChequeEspecial;

    public ContaCorrente(
            UUID id,
            String numeroConta,
            String agencia,
            BigDecimal saldo,
            StatusConta status,
            LocalDateTime dataCriacao,
            Cliente cliente,
            BigDecimal limiteChequeEspecial
    ) {
        super(id, numeroConta, agencia, saldo, status, dataCriacao, cliente);

        if (limiteChequeEspecial == null || limiteChequeEspecial.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O limite do cheque especial não pode ser nulo ou negativo.");
        }

        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    public BigDecimal consultarSaldoDisponivel() {
        return getSaldo().add(limiteChequeEspecial);
    }

    public BigDecimal getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }
}