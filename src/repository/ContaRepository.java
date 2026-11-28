package repository;

import model.ContaBancaria;

import java.util.List;
import java.util.UUID;

public interface ContaRepository {

    void salvar(ContaBancaria conta);

    ContaBancaria buscarPorId(UUID id);

    ContaBancaria buscarPorNumero(String numero);

    List<ContaBancaria> buscarPorCliente(UUID id);

    void atualizar(ContaBancaria conta);
}
