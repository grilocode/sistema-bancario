package repository;

import repository.impl.ClienteRepositoryImpl;
import repository.impl.ContaRepositoryImpl;
import repository.impl.TransacaoRepositoryImpl;
import repository.infrastructure.ConnectionFactory;

import java.sql.Connection;

public class DaoFactory {

    private static final ConnectionFactory CONNECTION_FACTORY = new ConnectionFactory();

    public static ClienteRepository createClienteDao() {
        Connection connection = CONNECTION_FACTORY.getConnection();
        return new ClienteRepositoryImpl(connection);
    }

    public static ContaRepository createContaDao() {
        Connection connection = CONNECTION_FACTORY.getConnection();
        ClienteRepository clienteRepository = new ClienteRepositoryImpl(connection);

        return new ContaRepositoryImpl(connection, clienteRepository);
    }

    public static TransacaoRepository createTransacaoDao() {
        Connection connection = CONNECTION_FACTORY.getConnection();
        ClienteRepository clienteRepository = new ClienteRepositoryImpl(connection);
        ContaRepository contaRepository = new ContaRepositoryImpl(connection, clienteRepository);

        return new TransacaoRepositoryImpl(connection, contaRepository);
    }
}