package model;

import enums.StatusConta;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class ContaCorrente extends ContaBancaria{

    private BigDecimal limiteChequeEspecial;

    public ContaCorrente(UUID id, String numeroConta, String agencia, BigDecimal saldo, StatusConta status, LocalDateTime dataCriacao, BigDecimal limiteChequeEspecial) {
        super(id, numeroConta, agencia, saldo, status, dataCriacao);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    public BigDecimal consultarSaldoDisponivel() {
        return getSaldo().add(limiteChequeEspecial);
    }
}
