package model;

import enums.StatusConta;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.UUID;

public class ContaPoupanca extends ContaBancaria {

    private final BigDecimal taxaJuros;

    public ContaPoupanca(
            UUID id,
            String numeroConta,
            String agencia,
            BigDecimal saldo,
            StatusConta status,
            LocalDateTime dataCriacao,
            Cliente cliente,
            BigDecimal taxaJuros
    ) {
        super(id, numeroConta, agencia, saldo, status, dataCriacao, cliente);

        if (taxaJuros == null || taxaJuros.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("A taxa de juros não pode ser nula ou negativa.");
        }

        this.taxaJuros = taxaJuros;
    }

    public BigDecimal calcularRendimento() {
        return getSaldo().multiply(taxaJuros).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal getTaxaJuros() {
        return taxaJuros;
    }
}