package repository.infrastructure;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectionFactory {

    public Properties loadProperties() {
        ClassLoader classLoader = ConnectionFactory.class.getClassLoader();

        try (InputStream inputStream = classLoader.getResourceAsStream("db.properties")) {

            if (inputStream == null) {
                throw new RuntimeException("Arquivo db.properties não encontrado.");
            }

            Properties properties = new Properties();
            properties.load(inputStream);

            return properties;

        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar as configurações do banco de dados.", e);
        }
    }

    public Connection getConnection() {
        try {
            Properties prop = loadProperties();

            String url = prop.getProperty("dburl");
            String user = prop.getProperty("user");
            String password = prop.getProperty("password");

            if (url == null || user == null || password == null) {
                throw new RuntimeException("Configurações do banco de dados incompletas. Verifique db.properties.");
            }

            return DriverManager.getConnection(url, user, password);

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar-se ao banco", e);
        }
    }
}
