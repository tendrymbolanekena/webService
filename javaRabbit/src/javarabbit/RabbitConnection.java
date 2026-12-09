package javarabbit;

import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class RabbitConnection {

    private Connection connection;

    public RabbitConnection(RabbitConfig config)
            throws IOException, TimeoutException {

        ConnectionFactory factory = new ConnectionFactory();

        factory.setHost(config.getHost());
        factory.setPort(config.getPort());
        factory.setUsername(config.getUsername());
        factory.setPassword(config.getPassword());

        this.connection = factory.newConnection();
    }

    public Connection getConnection() {
        return connection;
    }

    public void close() throws IOException {
        if (connection != null && connection.isOpen()) {
            connection.close();
        }
    }
}