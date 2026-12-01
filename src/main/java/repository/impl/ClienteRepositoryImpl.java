package repository.impl;

import model.Cliente;
import repository.ClienteRepository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ClienteRepositoryImpl implements ClienteRepository {

    private final Connection connection;

    public ClienteRepositoryImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void salvar(Cliente cliente) {
        String sql = "INSERT INTO clientes (id, nome, cpf, telefone, email, data_nascimento, data_cadastro) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setObject(1, cliente.getId());
            preparedStatement.setString(2, cliente.getNome());
            preparedStatement.setString(3, cliente.getCpf());
            preparedStatement.setString(4, cliente.getTelefone());
            preparedStatement.setString(5, cliente.getEmail());
            preparedStatement.setDate(6, Date.valueOf(cliente.getDataNascimento()));
            preparedStatement.setTimestamp(7, Timestamp.valueOf(cliente.getDataCadastro()));

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao cadastrar cliente no banco de dados.", e);
        }
    }

    @Override
    public Cliente buscarPorId(UUID id) {
        String sql = "SELECT * FROM clientes WHERE id = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setObject(1, id);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return instantiateCliente(resultSet);
                }
            }

            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar cliente pelo ID.", e);
        }
    }

    @Override
    public Cliente buscarPorCpf(String cpf) {
        String sql = "SELECT * FROM clientes WHERE cpf = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, cpf);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return instantiateCliente(resultSet);
                }
            }

            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar cliente pelo CPF.", e);
        }
    }

    @Override
    public List<Cliente> listarTodos() {
        String sql = "SELECT * FROM clientes";
        List<Cliente> clientes = new ArrayList<>();

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                clientes.add(instantiateCliente(resultSet));
            }

            return clientes;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar os clientes cadastrados.", e);
        }
    }

    @Override
    public void excluir(UUID id) {
        String sql = "DELETE FROM clientes WHERE id = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setObject(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir cliente pelo ID.", e);
        }
    }

    private Cliente instantiateCliente(ResultSet resultSet) throws SQLException {
        return new Cliente(
                resultSet.getObject("id", UUID.class),
                resultSet.getString("nome"),
                resultSet.getString("cpf"),
                resultSet.getString("telefone"),
                resultSet.getString("email"),
                resultSet.getDate("data_nascimento").toLocalDate(),
                resultSet.getTimestamp("data_cadastro").toLocalDateTime()
        );
    }
}