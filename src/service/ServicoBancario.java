package service;

import model.ContaBancaria;

import java.math.BigDecimal;

public class ServicoBancario {

    public void depositar(ContaBancaria conta, BigDecimal valor) {
        conta.depositar(valor);
    }

    public void sacar(ContaBancaria conta, BigDecimal valor) {
        conta.sacar(valor);
    }

    public void transferir(ContaBancaria contaOrigem, ContaBancaria contaDestino, BigDecimal valor) {
        contaOrigem.sacar(valor);
        contaDestino.depositar(valor);
    }
}
