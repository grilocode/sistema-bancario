package model;

import enums.StatusConta;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.UUID;

public class ContaPoupanca extends ContaBancaria {

    private BigDecimal taxaJuros;

    public ContaPoupanca(UUID id, String numeroConta, String agencia, BigDecimal saldo, StatusConta status, LocalDateTime dataCriacao, BigDecimal taxaJuros) {
        super(id, numeroConta, agencia, saldo, status, dataCriacao);
        this.taxaJuros = taxaJuros;
    }

    public BigDecimal calcularRendimento() {
        return getSaldo().multiply(taxaJuros).setScale(2, RoundingMode.HALF_UP);
    }
}
