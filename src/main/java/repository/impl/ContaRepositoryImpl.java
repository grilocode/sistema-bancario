package repository.impl;

import enums.StatusConta;
import enums.TipoConta;
import model.ContaBancaria;
import model.ContaCorrente;
import model.ContaPoupanca;
import repository.ClienteRepository;
import repository.ContaRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ContaRepositoryImpl implements ContaRepository {

    private final Connection connection;
    private final ClienteRepository clienteRepository;

    public ContaRepositoryImpl(Connection connection, ClienteRepository clienteRepository) {
        this.connection = connection;
        this.clienteRepository = clienteRepository;
    }

    @Override
    public void salvar(ContaBancaria conta) {
        String sql = "INSERT INTO contas (id, cliente_id, numero_conta, agencia, saldo, status, tipo_conta, limite_cheque_especial, taxa_juros, data_criacao) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        TipoConta tipoConta;

        if (conta instanceof ContaCorrente) {
            tipoConta = TipoConta.CORRENTE;
        } else if (conta instanceof ContaPoupanca) {
            tipoConta = TipoConta.POUPANCA;
        } else {
            throw new IllegalArgumentException("Tipo de conta não suportado.");
        }

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setObject(1, conta.getId());
            preparedStatement.setObject(2, conta.getCliente().getId());
            preparedStatement.setString(3, conta.getNumeroConta());
            preparedStatement.setString(4, conta.getAgencia());
            preparedStatement.setBigDecimal(5, conta.getSaldo());
            preparedStatement.setString(6, conta.getStatus().name());
            preparedStatement.setString(7, tipoConta.name());

            if (conta instanceof ContaCorrente corrente) {
                preparedStatement.setBigDecimal(8, corrente.getLimiteChequeEspecial());
                preparedStatement.setNull(9, Types.NUMERIC);
            } else if (conta instanceof ContaPoupanca poupanca) {
                preparedStatement.setNull(8, Types.NUMERIC);
                preparedStatement.setBigDecimal(9, poupanca.getTaxaJuros());
            }

            preparedStatement.setTimestamp(10, Timestamp.valueOf(conta.getDataCriacao()));
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar a conta no banco de dados.", e);
        }
    }

    @Override
    public ContaBancaria buscarPorId(UUID id) {
        String sql = "SELECT * FROM contas WHERE id = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setObject(1, id);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return instantiateContaBancaria(resultSet);
                }
            }

            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar a conta pelo ID.", e);
        }
    }

    @Override
    public ContaBancaria buscarPorNumero(String numero) {
        String sql = "SELECT * FROM contas WHERE numero_conta = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, numero);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return instantiateContaBancaria(resultSet);
                }
            }

            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar a conta pelo número.", e);
        }
    }

    @Override
    public List<ContaBancaria> buscarPorCliente(UUID id) {
        String sql = "SELECT * FROM contas WHERE cliente_id = ?";
        List<ContaBancaria> contas = new ArrayList<>();

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setObject(1, id);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    contas.add(instantiateContaBancaria(resultSet));
                }
            }

            return contas;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar as contas do cliente.", e);
        }
    }

    @Override
    public void atualizar(ContaBancaria conta) {
        String sql = "UPDATE contas SET numero_conta = ?, agencia = ?, saldo = ?, status = ? WHERE id = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, conta.getNumeroConta());
            preparedStatement.setString(2, conta.getAgencia());
            preparedStatement.setBigDecimal(3, conta.getSaldo());
            preparedStatement.setString(4, conta.getStatus().name());
            preparedStatement.setObject(5, conta.getId());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar a conta.", e);
        }
    }

    private ContaBancaria instantiateContaBancaria(ResultSet resultSet) throws SQLException {
        String tipoConta = resultSet.getString("tipo_conta");

        if ("CORRENTE".equals(tipoConta)) {
            return new ContaCorrente(
                    resultSet.getObject("id", UUID.class),
                    resultSet.getString("numero_conta"),
                    resultSet.getString("agencia"),
                    resultSet.getBigDecimal("saldo"),
                    StatusConta.valueOf(resultSet.getString("status")),
                    resultSet.getTimestamp("data_criacao").toLocalDateTime(),
                    clienteRepository.buscarPorId(resultSet.getObject("cliente_id", UUID.class)),
                    resultSet.getBigDecimal("limite_cheque_especial")
            );
        }

        if ("POUPANCA".equals(tipoConta)) {
            return new ContaPoupanca(
                    resultSet.getObject("id", UUID.class),
                    resultSet.getString("numero_conta"),
                    resultSet.getString("agencia"),
                    resultSet.getBigDecimal("saldo"),
                    StatusConta.valueOf(resultSet.getString("status")),
                    resultSet.getTimestamp("data_criacao").toLocalDateTime(),
                    clienteRepository.buscarPorId(resultSet.getObject("cliente_id", UUID.class)),
                    resultSet.getBigDecimal("taxa_juros")
            );
        }

        throw new SQLException("Tipo de conta desconhecido: " + tipoConta);
    }
}