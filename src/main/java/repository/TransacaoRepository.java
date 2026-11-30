package repository;

import model.Transacao;

import java.util.List;
import java.util.UUID;

public interface TransacaoRepository {

    void salvar(Transacao transacao);

    Transacao buscarPorId(UUID id);

    List<Transacao> buscarPorConta(UUID idConta);
}
