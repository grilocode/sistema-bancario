package repository;

import model.Cliente;

import java.util.List;
import java.util.UUID;

public interface ClienteRepository {

    void salvar(Cliente cliente);

    Cliente buscarPorId(UUID id);

    Cliente buscarPorCpf(String cpf);

    List<Cliente> listarTodos();

    void excluir(UUID id);
}
