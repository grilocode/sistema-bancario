package repository.impl;

import enums.StatusTransacao;
import enums.TipoTransacao;
import model.ContaBancaria;
import model.Transacao;
import repository.ContaRepository;
import repository.TransacaoRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class TransacaoRepositoryImpl implements TransacaoRepository {

    private final Connection connection;
    private final ContaRepository contaRepository;

    public TransacaoRepositoryImpl(Connection connection, ContaRepository contaRepository) {
        this.connection = connection;
        this.contaRepository = contaRepository;
    }

    @Override
    public void salvar(Transacao transacao) {
        String sql = "INSERT INTO transacoes (id, conta_origem_id, conta_destino_id, valor, tipo_transacao, status_transacao, descricao, data_criacao) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setObject(1, transacao.getId());

            if (transacao.getContaOrigem() != null) {
                preparedStatement.setObject(2, transacao.getContaOrigem().getId());
            } else {
                preparedStatement.setNull(2, Types.OTHER);
            }

            if (transacao.getContaDestinatario() != null) {
                preparedStatement.setObject(3, transacao.getContaDestinatario().getId());
            } else {
                preparedStatement.setNull(3, Types.OTHER);
            }

            preparedStatement.setBigDecimal(4, transacao.getValor());
            preparedStatement.setString(5, transacao.getTipoTransacao().name());
            preparedStatement.setString(6, transacao.getStatusTransacao().name());
            preparedStatement.setString(7, transacao.getDescricao());
            preparedStatement.setTimestamp(8, Timestamp.valueOf(transacao.getDataCriacao()));

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar transação.", e);
        }
    }

    @Override
    public Transacao buscarPorId(UUID id) {
        String sql = "SELECT * FROM transacoes WHERE id = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setObject(1, id);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return instantiateTransacao(resultSet);
                }
            }

            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar transação por ID.", e);
        }
    }

    @Override
    public List<Transacao> buscarPorConta(UUID idConta) {
        String sql = "SELECT * FROM transacoes WHERE conta_origem_id = ? OR conta_destino_id = ? ORDER BY data_criacao DESC";
        List<Transacao> transacoes = new ArrayList<>();

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setObject(1, idConta);
            preparedStatement.setObject(2, idConta);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    transacoes.add(instantiateTransacao(resultSet));
                }
            }

            return transacoes;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar transações da conta.", e);
        }
    }

    private Transacao instantiateTransacao(ResultSet resultSet) throws SQLException {
        UUID origemId = resultSet.getObject("conta_origem_id", UUID.class);
        UUID destinoId = resultSet.getObject("conta_destino_id", UUID.class);

        ContaBancaria contaOrigem = (origemId != null) ? contaRepository.buscarPorId(origemId) : null;
        ContaBancaria contaDestino = (destinoId != null) ? contaRepository.buscarPorId(destinoId) : null;

        return new Transacao(
                resultSet.getObject("id", UUID.class),
                resultSet.getBigDecimal("valor"),
                TipoTransacao.valueOf(resultSet.getString("tipo_transacao")),
                StatusTransacao.valueOf(resultSet.getString("status_transacao")),
                resultSet.getString("descricao"),
                resultSet.getTimestamp("data_criacao").toLocalDateTime(),
                contaOrigem,
                contaDestino
        );
    }
}